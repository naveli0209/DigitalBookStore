package com.bookstore.action;

import com.bookstore.dao.BookDAO;
import com.bookstore.model.Book;
import com.opensymphony.xwork2.ActionSupport;

import java.util.List;

/**
 * Fetches all books and sends to JSP
 */
public class BookAction extends ActionSupport {

    private List<Book> bookList;

    public List<Book> getBookList() {
        return bookList;
    }

    @Override
    public String execute() {

        BookDAO dao = new BookDAO();
        bookList = dao.getAllBooks();

        return SUCCESS;
    }
}