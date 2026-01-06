package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.example.demo.Model.Product;
import com.example.demo.Repository.ProductRepository;

@Service
public class ProductService {
    @Autowired 
    private ProductRepository productRepo;

    private final String UPLOAD_DIR = "uploads/";
    
    public void saveProduct(Product product, MultipartFile file) throws Exception {
        // Create folder if it doesn't exist
        java.io.File folder = new java.io.File(UPLOAD_DIR);
        if (!folder.exists()) folder.mkdirs();

        // Save file
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        java.nio.file.Path path = java.nio.file.Paths.get(UPLOAD_DIR + fileName);
        java.nio.file.Files.write(path, file.getBytes());

        // Save the filename to the DB (This name will be used by the JSP)
        product.setImagePath(fileName);
        productRepo.save(product);
    }
    
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    public void updateProduct(Product product) {
        // This will update the existing product because the 'id' is already set
        productRepo.save(product);
    }
    
    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }

  
    public java.util.List<Product> getAllProducts() {
        return productRepo.findAll();
    }
}