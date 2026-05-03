package com.bookstore.dao;

import com.bookstore.model.User;
import com.bookstore.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

/**
 * UserDAO handles all database operations related to User
 */
public class UserDAO {

    /**
     * Register new user
     */
    public boolean registerUser(User user) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.save(user);

            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Login user using email & password
     */
    public User loginUser(String email, String password) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "FROM User WHERE email = :email AND password = :password";

            Query<User> query = session.createQuery(hql, User.class);
            query.setParameter("email", email);
            query.setParameter("password", password);

            return query.uniqueResult();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Update user wallet balance
     */
    public void updateWallet(int userId, double newBalance) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            User user = session.get(User.class, userId);

            if (user != null) {
                user.setWallet_balance(newBalance);
                session.update(user);
            }

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    /**
     * Get user by ID
     */
    public User getUserById(int userId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(User.class, userId);
        }
    }
}