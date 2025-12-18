package com.jair.curso.springboot.app.springboot_crudjpa.repositories;

import org.springframework.data.repository.CrudRepository;

import com.jair.curso.springboot.app.springboot_crudjpa.entities.Product;

public interface ProductRespository extends CrudRepository<Product, Long> {
   
    boolean existsBySku(String sku);
}
