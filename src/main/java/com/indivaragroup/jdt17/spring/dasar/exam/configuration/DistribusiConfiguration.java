package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.DistribusiService;
import com.indivaragroup.jdt17.spring.dasar.exam.model.Gudang;
import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DistribusiConfiguration {
    @Bean
    public DistribusiService distribusiService(
            Gudang gudang,
            @Qualifier("motor1") Sales motor1,
            @Qualifier("motor2") Sales motor2,
            @Qualifier("motor3") Sales motor3,
            @Qualifier("mobil1") Sales mobil1,
            @Qualifier("mobil2") Sales mobil2
    ) {
        return new DistribusiService(gudang, motor1, motor2, motor3, mobil1, mobil2);
    }
}
