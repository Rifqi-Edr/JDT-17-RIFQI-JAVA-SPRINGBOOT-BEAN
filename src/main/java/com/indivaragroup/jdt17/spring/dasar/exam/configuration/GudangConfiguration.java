package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.model.Gudang;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GudangConfiguration {
    @Bean
    public Gudang gudangUtama() {
        return new Gudang("Gudang Utama", 1000);
    }
}
