package com.bookstore.action;

import com.bookstore.dao.BookDAO;
import com.bookstore.dao.OrderDAO;
import com.bookstore.dao.UserDAO;
import com.bookstore.model.Book;
import com.bookstore.model.Order;
import com.bookstore.model.User;
import com.opensymphony.xwork2.ActionSupport;
import org.apache.struts2.ServletActionContext;

import javax.servlet.http.HttpSession;

/**
 * Handles book purchase logic
 */
public class PurchaseAction extends ActionSupport {

    private int bookId;

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    @Override
    public String execute() {

        HttpSession session = ServletActionContext.getRequest().getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return ERROR;
        }

        BookDAO bookDAO = new BookDAO();
        Book book = bookDAO.getBookById(bookId);

        if (book == null) {
            return ERROR;
        }

        // Check wallet balance
        if (user.getWallet_balance() < book.getPrice()) {
            addActionError("Insufficient wallet balance");
            return ERROR;
        }

        // Deduct amount
        double newBalance = user.getWallet_balance() - book.getPrice();

        UserDAO userDAO = new UserDAO();
        userDAO.updateWallet(user.getId(), newBalance);

        // Update session
        user.setWallet_balance(newBalance);
        session.setAttribute("user", user);

        // Save order
        Order order = new Order();
        order.setUser_id(user.getId());
        order.setBook_id(bookId);

        OrderDAO orderDAO = new OrderDAO();
        orderDAO.saveOrder(order);

        addActionMessage("Book purchased successfully!");

        return SUCCESS;
    }
}