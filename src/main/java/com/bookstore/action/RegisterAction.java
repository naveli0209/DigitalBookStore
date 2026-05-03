package com.bookstore.action;

import com.bookstore.dao.UserDAO;
import com.bookstore.model.User;
import com.opensymphony.xwork2.ActionSupport;

/**
 * Handles user registration
 */
public class RegisterAction extends ActionSupport {

    private String name;
    private String email;
    private String password;

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String execute() {

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setWallet_balance(1000); // default balance
        user.setRole("USER");

        UserDAO dao = new UserDAO();

        if (dao.registerUser(user)) {
            return SUCCESS;
        } else {
            addActionError("Registration failed");
            return ERROR;
        }
    }
}