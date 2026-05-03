<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
    <title>Login - Digital Book Store</title>

    <!-- Bootstrap CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
		    background: linear-gradient(135deg, #667eea, #764ba2);
		    height: 100vh;
		}
		.form-control {
		    width: 100%;
		    padding: 10px;
	    	border-radius: 8px;
		}
		
		.btn-primary {
		    width: 100%;
		    border-radius: 8px;
		}
		.card {
		    border-radius: 15px;
		    padding: 30px !important;
		    width: 360px;
		}
		
		.btn {
		    border-radius: 8px;
		    padding: 10px;
		    font-weight: 500;
		}
    </style>
</head>

<body class="d-flex justify-content-center align-items-center">

<div class="card shadow p-4" style="width: 350px;">
    <h3 class="text-center mb-3">🔐 Login</h3>

    <!-- Error / Success Messages -->
    <s:actionerror cssClass="alert alert-danger"/>
    <s:actionmessage cssClass="alert alert-success"/>

	<s:form action="login" theme="simple">

	    <div class="mb-3">
	        <s:textfield name="email" cssClass="form-control" placeholder="Enter your email"/>
	    </div>
	
	    <div class="mb-3">
	        <s:password name="password" cssClass="form-control" placeholder="Enter your password"/>
	    </div>
	
	    <div class="mt-3">
	        <button type="submit" class="btn btn-primary w-100">Login</button>
	    </div>
	
	</s:form>
    <p class="text-center mt-3">
        New user? <a href="register.jsp">Register</a>
    </p>
</div>

</body>
</html>