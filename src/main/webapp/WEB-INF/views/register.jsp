<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
</head>
<body>
    <div class="login-container">
        
        <div class="login-box">
            <h2>Create Your Account 🚀</h2>
            
            <% if (request.getAttribute("error") != null) { %>
                <div style="color: red; margin-bottom: 15px; text-align: center;">
                    <%= request.getAttribute("error") %>
                </div>
            <% } %>
            
            <form action="/register" method="post">
                <input type="text" name="username" placeholder="Username" required>
                <input type="email" name="email" placeholder="Email Address" required>
                <input type="password" name="password" placeholder="Password" required minlength="4">
                <input type="password" name="confirmPassword" placeholder="Confirm Password" required minlength="4">
                <button type="submit">Register</button>
                <div style="margin-top: 20px; text-align: center;">
                    Already have an account? 
                    <a href="/login" style="text-decoration:none; color:#007bff; font-size:0.9rem;">Login here</a>
                </div>
            </form>
            
        </div>

    </div> </body>
    <link rel="stylesheet" type="text/css" href="/css/style.css?v=1">
</html>
