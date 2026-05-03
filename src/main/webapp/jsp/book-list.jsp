<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
    }
%>

<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
    <title>Dashboard</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f5f7fa;
        }
		       .card {
		    border-radius: 12px;
		    overflow: hidden;
		    transition: 0.3s;
		    height: 100%;
		}
		
		.card:hover {
		    transform: translateY(-5px);
		    box-shadow: 0 10px 20px rgba(0,0,0,0.2);
		}
		
		/* Image container */
		.image-box {
		    height: 320px;              /* bigger height for book cover */
		    display: flex;
		    align-items: center;
		    justify-content: center;
		    background: #f5f5f5;        /* nice background */
		}
		
		/* Image styling */
		.image-box img {
		    max-height: 100%;
		    max-width: 100%;
		    object-fit: contain;        /* IMPORTANT: no cropping */
		}
    </style>
</head>

<body>

<jsp:include page="navbar.jsp"/>

<div class="container mt-4">

    <!-- Messages -->
    <s:actionerror cssClass="alert alert-danger"/>
    <s:actionmessage cssClass="alert alert-success"/>

    <h2 class="text-center mb-4">📚 Available Books</h2>

    <div class="row">

        <s:iterator value="bookList">
            <div class="col-md-4 mb-4">
			    <div class="card shadow h-100">
			
			        <!-- Image Container -->
			        <div class="image-box">
			            <img src="<%= request.getContextPath() %>/<s:property value='image_path'/>"
			                 class="card-img-top"/>
			        </div>
			
			        <div class="card-body d-flex flex-column">
			
			            <h5 class="card-title"><s:property value="title"/></h5>
			
			            <p><strong>Author:</strong> <s:property value="author"/></p>
			            <p><strong>Price:</strong> &#8377;<s:property value="price"/></p>
			
			            <!-- Push buttons to bottom -->
			            <div class="mt-auto">
			
			                <s:form action="purchase" theme="simple">
			                    <s:hidden name="bookId" value="%{id}"/>
			                    <button type="submit" class="btn btn-success w-100 mb-2">Buy Now</button>
			                </s:form>
			
			                <s:form action="download" theme="simple">
			                    <s:hidden name="bookId" value="%{id}"/>
			                    <button type="submit" class="btn btn-primary w-100">Download PDF</button>
			                </s:form>
			
			            </div>
			
			        </div>
			    </div>
			</div>
        </s:iterator>

    </div>

</div>

</body>
</html>