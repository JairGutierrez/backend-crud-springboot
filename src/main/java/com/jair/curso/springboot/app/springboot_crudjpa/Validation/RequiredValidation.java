package com.jair.curso.springboot.app.springboot_crudjpa.Validation;

import org.springframework.util.StringUtils;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RequiredValidation implements ConstraintValidator<IsRequired, String> {

    @Override
    public boolean isValid(String value,  ConstraintValidatorContext context) {
        // return value != null && !value.isEmpty() && !value.isBlank(); // se pueden usar cualquiera de las dos
        return StringUtils.hasText(value);
    }
}
