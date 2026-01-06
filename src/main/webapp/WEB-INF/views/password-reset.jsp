<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Reset Password</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css?v=2">
</head>
<body>
    <div class="login-container">
        <div class="login-box">
            <h2>Reset Password</h2>
            <form action="/password-reset" method="post">
                <div class="form-group">
                    <input type="text" name="username" placeholder="Username" required>
                </div>
                <div class="form-group">
                    <input type="text" name="secretKey" placeholder="Secret Recovery Key" required>
                </div>
                <div class="form-group">
                    <input type="password" name="newPassword" placeholder="New Password" required>
                </div>
                <button type="submit">Update Password</button>
            </form>
            
            <c:if test="${not empty error}">
                <p style="color:red; margin-top:15px;">${error}</p>
            </c:if>
            
            <div style="margin-top: 20px;">
                <a href="/login" style="text-decoration:none; color:#666; font-size:0.9rem;">Back to Login</a>
            </div>
        </div>
    </div>
</body>
</html>