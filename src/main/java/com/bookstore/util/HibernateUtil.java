package com.bookstore.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hibernate Utility Class
 * 
 * This class is responsible for:
 * - Loading hibernate.cfg.xml
 * - Creating SessionFactory (only once)
 * - Providing SessionFactory throughout the application
 */
public class HibernateUtil {

    // Single SessionFactory instance (best practice)
    private static final SessionFactory sessionFactory;

    // Static block runs only once when class is loaded
    static {
        try {
            // Load configuration from resources/hibernate.cfg.xml
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml") // reads from classpath
                    .buildSessionFactory();

        } catch (Throwable ex) {
            System.err.println("❌ SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Returns SessionFactory object
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}