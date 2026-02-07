<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Product Management</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css?v=1">
</head>
<body>
    <div class="container">
        <h2>Welcome to Product Management System!<3</h2>
		
		<h3 style="text-align: center;">Get started by entering your product details:</h3>
        
        <form action="/product/add" method="post" enctype="multipart/form-data">
            <div class="form-group">
                <input type="text" name="title" placeholder="Title" required>
            </div>
            <div class="form-group">
                <input type="number" name="quantity" placeholder="Quantity" required>
            </div>
            <div class="form-group">
                <input type="text" name="size" placeholder="Size" required>
            </div>
            <div class="form-group">
                <label>Image:</label>
                <input type="file" name="imageFile" accept="image/*" required>
            </div>
            <button type="submit">Add Product</button>
        </form>

        <hr>
	<div class="table-wrapper">
        <table>
            <thead>
                <tr>
                    <th>S.No.</th>
                    <th>Title</th>
                    <th>Quantity</th>
                    <th>Size</th>
                    <th>Image</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="product" items="${productList}" varStatus="status">
                    <tr>
                        <td>${status.count}</td>
                        <td>${product.title}</td>
                        <td>${product.quantity}</td>
                        <td>${product.size}</td>
						
						<td>
						    <img src="/uploads/${product.imagePath}">
						</td>
						<td>
                            <a href="/product/edit/${product.id}"><img src="/images/pen.png" class="action-icon" alt="Edit"></a>
                            <a href="/product/delete/${product.id}"><img src="/images/cross.png" class="action-icon" alt="Delete"></a>
                        </td>
                    </tr>
                </c:forEach>
				
            </tbody>
        </table>
       
    </div>
	
	<c:if test="${not empty message}">
	    <div>${message}</div>
	</c:if>
</body>
</html>