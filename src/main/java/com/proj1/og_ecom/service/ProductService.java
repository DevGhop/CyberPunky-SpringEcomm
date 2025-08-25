package com.proj1.og_ecom.service;

import com.proj1.og_ecom.model.Product;
import com.proj1.og_ecom.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo prodRepo;

    public List<Product> getAllProducts() {
        return prodRepo.findAll();
    }

    public List<Product> searchProducts(String keyword) {
        return prodRepo.searchProducts(keyword);
    }
    public Product getProductById(int id) {
        return prodRepo.findById(id).orElse(null);
    }
    public Product addProduct(Product product) {
        return prodRepo.save(product);
    }
    public Product updateProduct(int id,Product product){
        if(prodRepo.existsById(id)){
            product.setId(id);
            return prodRepo.save(product);
        }else {
            return null;
        }
    }
    public void deleteProduct(int id) {
        prodRepo.deleteById(id);
    }
}
