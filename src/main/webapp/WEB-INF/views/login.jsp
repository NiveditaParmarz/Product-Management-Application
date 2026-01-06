<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
</head>
<body>
    <div class="login-container">
        
        <div class="login-box">
            <h2>Login</h2>
			
			
            <form action="/login" method="post">
                <input type="text" name="username" placeholder="Username" required>
                <input type="password" name="password" placeholder="Password" required>
                <button type="submit">Login</button>
				<div style="margin-top: 20px;">
				    <a href="/password-reset" style="text-decoration:none; color:#666; font-size:0.9rem;">Forgot Password?</a>
				</div>
            </form>
            
            
        </div>

    </div> </body>
	<link rel="stylesheet" type="text/css" href="/css/style.css?v=1">
</html>