package com.jair.curso.springboot.app.springboot_crudjpa.Validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = ExistByUserNameValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ExistByUserName {

    String message() default "Ya existe en la base de datos escoga otro username.";

    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};

}
