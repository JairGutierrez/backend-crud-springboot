package com.jair.curso.springboot.app.springboot_crudjpa.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jair.curso.springboot.app.springboot_crudjpa.entities.Product;
import com.jair.curso.springboot.app.springboot_crudjpa.repositories.ProductRespository;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRespository productRespository;

    @Transactional(readOnly = true)
    @Override
    public List<Product> findAll() {
        return (List<Product>) productRespository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Product> findById(Long id) {
        return productRespository.findById(id);
    }

    @Transactional
    @Override
    public Product save(Product product) {
        return productRespository.save(product);
    }

    @Transactional
    @Override
    public Optional<Product> update(Long id, Product product) {
        Optional<Product> productOptional = productRespository.findById(id);

        if (productOptional.isPresent()) {
            Product proDB = productOptional.orElseThrow();
            proDB.setSku(product.getSku());
            proDB.setName(product.getName());
            proDB.setPrice(product.getPrice());
            proDB.setDescription(product.getDescription());
            return Optional.of(productRespository.save(proDB));
        }
        return productOptional;
    }

    @Transactional
    @Override
    public Optional<Product> delete(Long id) {
        Optional<Product> productOptional = productRespository.findById(id);
        productOptional.ifPresent(proDB -> {
            productRespository.delete(proDB);
        });
        return productOptional;
    }    
    // public void delete(Long id) {
    //     productRespository.deleteById(id);
    // }

    @Override
    @Transactional(readOnly = true)
    public boolean existsBySku(String sku) {
        return productRespository.existsBySku(sku);
    }

}
