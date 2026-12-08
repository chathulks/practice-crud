package edu.eshop.controller;

import edu.eshop.dto.Product;
import edu.eshop.service.impl.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    final ProductServiceImpl service;

    @PostMapping("/new-product")
    public boolean newProduct(@RequestBody Product product){
        return service.newProduct(product);
    }

    @GetMapping("/get-all")
    public List<Product> getAll(){
        return service.getAll();
    }

    @GetMapping("/search-by-id/{id}")
    public Product searchById(@PathVariable Integer id){
        return service.searchById(id);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public boolean deleteById(@PathVariable Integer id){
        return service.deleteById(id);
    }

    @PatchMapping("/update-product")
    public boolean updateProduct(@RequestBody Product product){
        return service.updateProduct(product);
    }

}
