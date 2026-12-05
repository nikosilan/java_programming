package dao;

import datasource.MariaDbJpaConnection;
import entity.Currency;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceException;

import java.util.List;


public class CurrencyDao {

   
    public Currency find(String abbreviation) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        return em.find(Currency.class, abbreviation);
    }

 
    public double getExchangeRate(String abbreviation) {
        Currency currency = find(abbreviation);
        if (currency == null) {
            throw new EntityNotFoundException(
                    "Currency " + abbreviation + " was not found in the database.");
        }
        return currency.getRate();
    }

    
    public List<Currency> findAll() {
        EntityManager em = MariaDbJpaConnection.getInstance();
        // Make sure fresh data is read instead of cached entities
        em.clear();
        return em.createQuery("select c from Currency c order by c.abbreviation", Currency.class)
                .getResultList();
    }

    public void persist(Currency currency) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        try {
            em.getTransaction().begin();
            em.persist(currency);
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.isOpen() && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            
            MariaDbJpaConnection.reset();
            throw e;
        }
    }
}
