<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Product</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css?v=1">
</head>
<body>
    <div class="container">
        <h2>Edit Product Details</h2>
        
        <form action="/product/update" method="post">
            <input type="hidden" name="id" value="${product.id}">
            <input type="hidden" name="imagePath" value="${product.imagePath}">

            <div class="form-group">
                <label>Title:</label>
                <input type="text" name="title" value="${product.title}" required>
            </div>
            <div class="form-group">
                <label>Quantity:</label>
                <input type="number" name="quantity" value="${product.quantity}" required>
            </div>
            <div class="form-group">
                <label>Size:</label>
                <input type="text" name="size" value="${product.size}" required>
            </div>
            
            <button type="submit">Update Product</button>
            <br><br>
            <a href="/dashboard" style="display:block; text-align:center; color:#666;">Cancel</a>
        </form>
    </div>
</body>
</html>