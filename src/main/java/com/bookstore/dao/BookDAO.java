package com.bookstore.dao;

import com.bookstore.model.Book;
import com.bookstore.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

/**
 * BookDAO handles book-related database operations
 */
public class BookDAO {

    /**
     * Fetch all books from DB
     */
    public List<Book> getAllBooks() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery("FROM Book", Book.class).list();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get single book by ID
     */
    public Book getBookById(int bookId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.get(Book.class, bookId);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Add new book (Admin)
     */
    public boolean addBook(Book book) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.save(book);

            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        }
    }
}