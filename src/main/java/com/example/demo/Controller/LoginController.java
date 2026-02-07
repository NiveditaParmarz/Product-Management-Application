package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.Model.User;
import com.example.demo.Model.Product;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Service.ProductService;
import com.example.demo.Service.UserService;

@Controller
public class LoginController {

	@Autowired
	private UserService userService;
	
	@Autowired
	private ProductService productService;
	
	@GetMapping("/")
    public String showLoginPage() {
        return "login"; 
    }
    
    @GetMapping("/login")
    public String showLoginPageDirect(@RequestParam(required = false) String error, 
                                   @RequestParam(required = false) String logout,
                                   Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid credentials!");
        }
        if (logout != null) {
            model.addAttribute("message", "You have been logged out successfully.");
        }
        return "login"; 
    }
	
	@GetMapping("/dashboard")
	public String showDashboard(Model model, Authentication authentication) {
		User loggedInUser = (User) authentication.getPrincipal();
		
		// Get products only for the logged-in user
		java.util.List<Product> products = productService.getProductsByUser(loggedInUser);
	    model.addAttribute("productList", products);
	    model.addAttribute("loggedInUser", loggedInUser); // Add user info to display
	    return "dashboard";
	}
	
    @GetMapping("/password-reset")
    public String showResetPage() {
        return "password-reset"; 
    }

    @PostMapping("/password-reset")
    public String handlePasswordReset(@RequestParam String username, 
                                      @RequestParam String secretKey, 
                                      @RequestParam String newPassword, 
                                      Model model) {
        
        //secret key (hardcoded for simplicity)
        if (!"JORDAN123".equals(secretKey)) {
            model.addAttribute("error", "Invalid Secret Recovery Key!");
            return "password-reset";
        }

        try {
            userService.updateUserPassword(username, newPassword);
            return "login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "password-reset";
        }
    }
	
}