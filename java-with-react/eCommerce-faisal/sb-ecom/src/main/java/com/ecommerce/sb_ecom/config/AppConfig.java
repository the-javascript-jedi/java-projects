package com.ecommerce.sb_ecom.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// @Configuration marks this class as a source of Spring bean definitions.
@Configuration
public class AppConfig {
    // @Bean registers the returned ModelMapper instance in the Spring container,
    // so it can be injected anywhere (like CategoryServiceImpl) instead of creating "new ModelMapper()" everywhere.
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
