package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.example.demo.Model.Product;
import com.example.demo.Model.User;
import com.example.demo.Repository.ProductRepository;

@Service
public class ProductService {
    @Autowired 
    private ProductRepository productRepo;

    private final String UPLOAD_DIR = "uploads/";
    
    public void saveProduct(Product product, MultipartFile file, User user) throws Exception {
        // Create folder if it doesn't exist
        java.io.File folder = new java.io.File(UPLOAD_DIR);
        if (!folder.exists()) folder.mkdirs();

        // Save file
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        java.nio.file.Path path = java.nio.file.Paths.get(UPLOAD_DIR + fileName);
        java.nio.file.Files.write(path, file.getBytes());

        // Save filename to DB (This name will be used by JSP)
        product.setImagePath(fileName);
        product.setUser(user);
        productRepo.save(product);
    }
    
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    public void updateProduct(Product product) {
        // This will update existing product because 'id' is already set
        productRepo.save(product);
    }
    
    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }

    public java.util.List<Product> getAllProducts() {
        return productRepo.findAll();
    }
    
    public java.util.List<Product> getProductsByUser(User user) {
        return productRepo.findByUser(user);
    }
    
    public java.util.List<Product> getProductsByUserId(Long userId) {
        return productRepo.findByUserId(userId);
    }
}