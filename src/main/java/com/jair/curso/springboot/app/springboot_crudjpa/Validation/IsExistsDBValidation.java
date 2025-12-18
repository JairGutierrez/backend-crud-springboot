package com.jair.curso.springboot.app.springboot_crudjpa.Validation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.jair.curso.springboot.app.springboot_crudjpa.services.ProductService;

import jakarta.validation.ConstraintValidator;

@Component
public class IsExistsDBValidation implements ConstraintValidator<IsExistsDB, String> {
    // Inyectar el repositorio
    @Autowired
    private ProductService productService;

    @Override
    public boolean isValid(String value, jakarta.validation.ConstraintValidatorContext context) {
        if (productService == null) {
            return true;
        }
        
        return !productService.existsBySku(value);
    }
}
