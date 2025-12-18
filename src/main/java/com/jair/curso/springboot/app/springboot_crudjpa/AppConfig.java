package com.jair.curso.springboot.app.springboot_crudjpa;


import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:messages.properties")
public class AppConfig {
    // Configuration beans can be defined here
    // @Bean
    // public MessageSource messageSource () {
    //     ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
    //     messageSource.setBasename("classpath:messages");
    //     messageSource.setDefaultEncoding("UTF-8");
    //     return messageSource;
    // }
}
