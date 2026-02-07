<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <div class="login-container">
        
        <div class="login-box">
            <h2>Product Management Portal📊🗂️</h2>
            
            <c:if test="${error != null}">
                <div style="color: red; margin-bottom: 15px; text-align: center;">
                    ${error}
                </div>
            </c:if>
            
            <c:if test="${message != null}">
                <div style="color: green; margin-bottom: 15px; text-align: center;">
                    ${message}
                </div>
            </c:if>
			
            <form action="/login" method="post">
                <div>
                    <input type="text" name="username" placeholder="Username" required>
                </div>
                <div>
                    <input type="password" name="password" placeholder="Password" required>
                </div>
                <div>
                    <button type="submit">Login</button>
                </div>
				<div style="margin-top: 20px;">
				    <a href="/password-reset" style="text-decoration:none; color:#666; font-size:0.9rem;">Forgot Password?</a>
				</div>
				<div style="margin-top: 10px; text-align: center;">
				    Don't have an account? 
				    <a href="/register" style="text-decoration:none; color:#007bff; font-size:0.9rem;">Register here</a>
				</div>
            </form>
            
        </div>

    </div> </body>
	<link rel="stylesheet" type="text/css" href="/css/style.css?v=1">
</html>