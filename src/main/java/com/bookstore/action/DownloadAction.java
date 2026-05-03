package com.bookstore.action;

import com.bookstore.dao.BookDAO;
import com.bookstore.dao.OrderDAO;
import com.bookstore.model.Book;
import com.bookstore.model.User;
import com.opensymphony.xwork2.ActionSupport;
import org.apache.struts2.ServletActionContext;

import javax.servlet.http.HttpSession;
import java.io.InputStream;

/**
 * Allows download only if user has purchased the book
 */
public class DownloadAction extends ActionSupport {

    private int bookId;
    private InputStream fileInputStream;

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public InputStream getFileInputStream() {
        return fileInputStream;
    }

    @Override
    public String execute() throws Exception {

        HttpSession session = ServletActionContext.getRequest().getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) return ERROR;

        OrderDAO orderDAO = new OrderDAO();

        // Check purchase
        if (!orderDAO.hasPurchased(user.getId(), bookId)) {
            addActionError("Please purchase the book first!");
            return ERROR;
        }

        // Get book
        BookDAO bookDAO = new BookDAO();
        Book book = bookDAO.getBookById(bookId);

        // Load file
        String filePath = ServletActionContext.getServletContext()
                .getRealPath("/") + book.getPdf_path();

        fileInputStream = new java.io.FileInputStream(filePath);

        return SUCCESS;
    }
}