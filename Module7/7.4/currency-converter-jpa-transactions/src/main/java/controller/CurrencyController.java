package controller;

import dao.CurrencyDao;
import dao.TransactionDao;
import entity.Currency;
import entity.Transaction;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;


public class CurrencyController {

    private final CurrencyDao currencyDao = new CurrencyDao();
    private final TransactionDao transactionDao = new TransactionDao();

    public List<Currency> getCurrencies() {
        return currencyDao.findAll();
    }

 
    public double convert(double amount, String fromAbbreviation, String toAbbreviation) {
        Currency from = findCurrency(fromAbbreviation);
        Currency to = findCurrency(toAbbreviation);
        double result = amount / from.getRate() * to.getRate();

        transactionDao.persist(new Transaction(amount, from, to));
        return result;
    }

    private Currency findCurrency(String abbreviation) {
        Currency currency = currencyDao.find(abbreviation);
        if (currency == null) {
            throw new EntityNotFoundException(
                    "Currency " + abbreviation + " was not found in the database.");
        }
        return currency;
    }

 
    public void addCurrency(String abbreviation, String name, double rate) {
        String abbr = abbreviation == null ? "" : abbreviation.trim().toUpperCase();
        String cleanName = name == null ? "" : name.trim();

        if (!abbr.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("The abbreviation must consist of exactly three letters.");
        }
        if (cleanName.isEmpty() || cleanName.length() > 50) {
            throw new IllegalArgumentException("The name must be 1-50 characters long.");
        }
        if (!(rate > 0) || Double.isInfinite(rate)) {
            throw new IllegalArgumentException("The exchange rate must be a positive number.");
        }
        if (currencyDao.find(abbr) != null) {
            throw new IllegalArgumentException("Currency " + abbr + " already exists.");
        }
        currencyDao.persist(new Currency(abbr, cleanName, rate));
    }
}
