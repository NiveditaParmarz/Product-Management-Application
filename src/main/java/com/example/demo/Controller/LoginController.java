package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.Model.Admin;
import com.example.demo.Model.Product;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Repository.AdminRepository;
import com.example.demo.Service.ProductService;

@Controller
public class LoginController {

	@Autowired
	private AdminRepository adminRepo;
	
	@Autowired
	private ProductService productService;
	
	@GetMapping("/")
    public String showLoginPage() {
        return "login"; 
    }

	@PostMapping("/login")
	public String handleLogin(@RequestParam String username, @RequestParam String password, Model model) {
	    Admin admin = adminRepo.findById(username).orElse(null);
	    if (admin != null && admin.getPassword().equals(password)) {
	        return "redirect:/dashboard";
	    }
	    model.addAttribute("error", "Invalid Credentials!");
	    return "login";
	}
	
	@GetMapping("/dashboard")
	public String showDashboard(Model model) {
		java.util.List<Product> products = productService.getAllProducts();
	    model.addAttribute("productList", products); 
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

        // 2. Findadmin by username
        Admin admin = adminRepo.findById(username).orElse(null);
        
        if (admin != null) {
            // 3. Update the password and save back to MySQL
            admin.setPassword(newPassword);
            adminRepo.save(admin);   
            return "login";
        }
        
        model.addAttribute("error", "Username not found!");
        return "password-reset";
    }
	
}