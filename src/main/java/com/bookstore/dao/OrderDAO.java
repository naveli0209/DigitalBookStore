package com.bookstore.dao;

import com.bookstore.model.Order;
import com.bookstore.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

/**
 * OrderDAO handles purchase and order validation
 */
public class OrderDAO {

    /**
     * Save purchase order
     */
    public boolean saveOrder(Order order) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.save(order);

            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Check if user already purchased the book
     */
    public boolean hasPurchased(int userId, int bookId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            String hql = "FROM Order WHERE user_id = :uid AND book_id = :bid";

            List<Order> list = session.createQuery(hql, Order.class)
                    .setParameter("uid", userId)
                    .setParameter("bid", bookId)
                    .list();

            return !list.isEmpty();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}