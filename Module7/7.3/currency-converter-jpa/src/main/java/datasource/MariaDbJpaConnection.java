package datasource;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


public class MariaDbJpaConnection {

    private static final String UNIT_NAME = "CurrencyMariaDbUnit";

    private static EntityManagerFactory emf = null;
    private static EntityManager em = null;

    private MariaDbJpaConnection() {
    }

    public static synchronized EntityManager getInstance() {
        if (em == null || !em.isOpen()) {
            if (emf == null || !emf.isOpen()) {
                emf = Persistence.createEntityManagerFactory(UNIT_NAME);
            }
            em = emf.createEntityManager();
        }
        return em;
    }

    
    public static synchronized void reset() {
        if (em != null && em.isOpen()) {
            try {
                em.close();
            } catch (RuntimeException ignored) {
                
            }
        }
        em = null;
    }

    public static synchronized void terminate() {
        reset();
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
        emf = null;
    }
}
