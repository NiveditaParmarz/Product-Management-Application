package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.Model.Product;
import com.example.demo.Service.ProductService;

@Controller
public class ProductController {
	@Autowired
    private ProductService productService;
	
	@GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/dashboard";
    }
	
	// 1. Show the Edit Page
	@GetMapping("/product/edit/{id}")
	public String showEditPage(@PathVariable Long id, Model model) {
	    Product product = productService.getProductById(id);
	    model.addAttribute("product", product);
	    return "edit-product"; 
	}

	// 2. Handle the Update request
	@PostMapping("/product/update")
	public String updateProduct(@ModelAttribute("product") Product product) {
	    productService.updateProduct(product);
	    return "redirect:/dashboard";
	}
	
	@PostMapping("/product/add")
    public String addProduct(@RequestParam("title") String title,
                             @RequestParam("quantity") int quantity,
                             @RequestParam("size") String size,
                             @RequestParam("imageFile") MultipartFile file,
                             RedirectAttributes redirectAttributes) {
        try {
            // 1. Individual File Size Validation (1MB)
            if (file.getSize() > 1024 * 1024) {
                redirectAttributes.addFlashAttribute("message", "Error: File too large! Max 1MB allowed.");
                return "redirect:/dashboard";
            }

            // 2. Create Product Object
            Product product = new Product();
            product.setTitle(title);
            product.setQuantity(quantity);
            product.setSize(size);

            // 3. Save via Service
            productService.saveProduct(product, file);

            redirectAttributes.addFlashAttribute("message", "Product added successfully!");
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "Upload failed: " + e.getMessage());
        }
        
       

        return "redirect:/dashboard";
    }
}
