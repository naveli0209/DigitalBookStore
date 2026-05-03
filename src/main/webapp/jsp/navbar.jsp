<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.bookstore.model.User" %>

<%
    User user = (User) session.getAttribute("user");
%>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow">
    <div class="container-fluid">

        <!-- Logo -->
        <a class="navbar-brand fw-bold" href="books">
            📚 DigitalBookStore
        </a>

        <!-- Right Side -->
        <div class="d-flex align-items-center">

            <% if (user != null) { %>

                <!-- User Name -->
                <span class="text-light me-3">
                    👤 <strong><%= user.getName() %></strong>
                </span>

                <!-- Wallet -->
                <span class="text-warning me-3">
                    💰 &#8377;<%= user.getWallet_balance() %>
                </span>

                <!-- Admin Button -->
                <% if ("ADMIN".equals(user.getRole())) { %>
                    <a href="admin/add-book.jsp" class="btn btn-warning btn-sm me-2">
                        Add Book
                    </a>
                <% } %>

                <!-- Logout -->
                <a href="logout" class="btn btn-outline-light btn-sm">
                    Logout
                </a>

            <% } %>

        </div>

    </div>
</nav>