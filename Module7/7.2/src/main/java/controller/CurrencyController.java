package controller;

import dao.CurrencyDao;
import entity.Currency;

import java.sql.SQLException;
import java.util.List;

public class CurrencyController {

    private final CurrencyDao currencyDao = new CurrencyDao();

    public List<Currency> getCurrencies() throws SQLException {
        return currencyDao.getAllCurrencies();
    }


    public double convert(double amount, String fromAbbreviation, String toAbbreviation)
            throws SQLException {
        double fromRate = currencyDao.getExchangeRate(fromAbbreviation);
        double toRate = currencyDao.getExchangeRate(toAbbreviation);
        return amount / fromRate * toRate;
    }
}
