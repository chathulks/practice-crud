package edu.eshop.service;

import edu.eshop.dto.Product;

import java.util.List;

public interface ProductService {
    boolean newProduct(Product product);
    List<Product> getAll();
    Product searchById(Integer id);
    boolean deleteById(Integer id);
    boolean updateProduct(Product product);
}
