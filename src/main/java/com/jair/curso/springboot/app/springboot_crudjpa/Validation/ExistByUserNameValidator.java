package com.jair.curso.springboot.app.springboot_crudjpa.Validation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.jair.curso.springboot.app.springboot_crudjpa.services.UserService;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

@Component
public class ExistByUserNameValidator implements ConstraintValidator<ExistByUserName, String> {

    @Autowired
    private UserService userService;

    @Override
    public boolean isValid(String username, ConstraintValidatorContext context) {
        if (userService == null ) {
            return true;
        } 
            
        return !userService.existByUsername(username);
    }
}