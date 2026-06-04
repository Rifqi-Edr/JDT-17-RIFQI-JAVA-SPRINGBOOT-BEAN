package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.dto.HelloDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanNameConfiguration {

    @Bean(name = "fooBean")
    public HelloDTO helloDTO() {
        return new HelloDTO();
    }
    @Bean(name = "barBean")
    public HelloDTO helloDTO2() {
        return new HelloDTO();
    }
}
