<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - Digital Book Store</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(135deg, #43cea2, #185a9d);
            height: 100vh;
        }

        .register-card {
            width: 380px;
            border-radius: 15px;
            padding: 30px;
        }

        .form-control {
            width: 100%;
            border-radius: 8px;
            height: 42px;
        }

        .btn-success {
            width: 100%;
            border-radius: 8px;
            height: 42px;
            font-weight: 500;
        }
    </style>
</head>

<body class="d-flex justify-content-center align-items-center">

<div class="card register-card shadow">

    <h3 class="text-center mb-4">Register</h3>

    <!-- Error / Success Messages -->
    <s:actionerror cssClass="alert alert-danger"/>
    <s:actionmessage cssClass="alert alert-success"/>

    <!-- FORM -->
    <s:form action="register" theme="simple">

        <div class="mb-3">
            <s:textfield name="name" cssClass="form-control" placeholder="Enter your name"/>
        </div>

        <div class="mb-3">
            <s:textfield name="email" cssClass="form-control" placeholder="Enter your email"/>
        </div>

        <div class="mb-3">
            <s:password name="password" cssClass="form-control" placeholder="Enter your password"/>
        </div>

        <div class="mt-3">
            <button type="submit" class="btn btn-success w-100">
                Register
            </button>
        </div>

    </s:form>

    <p class="text-center mt-3">
        Already have an account? <a href="login.jsp">Login</a>
    </p>

</div>

</body>
</html>