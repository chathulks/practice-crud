package edu.eshop.service.impl;

import edu.eshop.dto.Product;
import edu.eshop.entity.ProductEntity;
import edu.eshop.repository.ProductRepository;
import edu.eshop.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    final ProductRepository repository;

    @Override
    public boolean newProduct(Product product) {

        ProductEntity productEntity = new ModelMapper().map(product,ProductEntity.class);
        repository.save(productEntity);
        return true;

    }

    @Override
    public List<Product> getAll() {

        List<ProductEntity> list = repository.findAll();
        ArrayList<Product> products = new ArrayList<>();

        list.forEach(productEntity -> products.add(new ModelMapper().map(productEntity, Product.class)));
        return products;

    }

    @Override
    public Product searchById(Integer id) {

        return new ModelMapper().map(repository.findById(id),Product.class);

    }

    @Override
    public boolean deleteById(Integer id) {
        repository.deleteById(id);
        return true;
    }

    @Override
    public boolean updateProduct(Product product) {

        repository.save(new ModelMapper().map(product,ProductEntity.class));
        return true;

    }
}
