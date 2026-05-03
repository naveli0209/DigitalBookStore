package com.bookstore.action;

import com.bookstore.dao.UserDAO;
import com.bookstore.model.User;
import com.opensymphony.xwork2.ActionSupport;
import org.apache.struts2.ServletActionContext;

import javax.servlet.http.HttpSession;

/**
 * Handles user login
 */
public class LoginAction extends ActionSupport {

    private String email;
    private String password;

    // Getters & Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String execute() {

        UserDAO dao = new UserDAO();
        User user = dao.loginUser(email, password);

        if (user != null) {
            // Store user in session
            HttpSession session = ServletActionContext.getRequest().getSession();
            session.setAttribute("user", user);

            return SUCCESS;
        } else {
            addActionError("Invalid email or password");
            return ERROR;
        }
    }
}