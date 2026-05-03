<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Book</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(135deg, #ff7e5f, #feb47b);
            height: 100vh;
        }

        .card-box {
            width: 420px;
            border-radius: 15px;
            padding: 30px;
        }

        .form-control {
            border-radius: 8px;
            height: 42px;
        }

        .btn-dark {
            border-radius: 8px;
            height: 42px;
            font-weight: 500;
        }

        .form-label {
            margin-bottom: 5px;
            font-weight: 500;
        }
    </style>
</head>

<body class="d-flex justify-content-center align-items-center">

<div class="card shadow card-box">

    <h3 class="text-center mb-4">Add Book</h3>

    <!-- Messages -->
    <s:actionerror cssClass="alert alert-danger"/>
    <s:actionmessage cssClass="alert alert-success"/>

    <s:form action="addBook" enctype="multipart/form-data" theme="simple">

        <div class="mb-3">
            <label class="form-label">Title</label>
            <s:textfield name="title" cssClass="form-control" placeholder="Enter book title"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Author</label>
            <s:textfield name="author" cssClass="form-control" placeholder="Enter author name"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Price</label>
            <s:textfield name="price" cssClass="form-control" placeholder="Enter price"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Upload PDF</label>
            <s:file name="fileUpload" cssClass="form-control"/>
        </div>
        
        <div class="mb-3">
		    <label class="form-label">Upload Image</label>
		    <s:file name="imageUpload" cssClass="form-control"/>
		</div>

        <div class="mt-3">
            <button type="submit" class="btn btn-dark w-100">
                Add Book
            </button>
        </div>

    </s:form>

</div>

</body>
</html>