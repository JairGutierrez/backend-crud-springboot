package com.jair.curso.springboot.app.springboot_crudjpa.services;

import java.util.List;

import com.jair.curso.springboot.app.springboot_crudjpa.entities.User;

public interface UserService {
    
    List<User> findAll();

    User save(User user);

    boolean existByUsername(String username);
}
