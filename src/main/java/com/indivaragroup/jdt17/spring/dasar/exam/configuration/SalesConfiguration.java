package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;
import com.indivaragroup.jdt17.spring.dasar.exam.service.SalesMobil;
import com.indivaragroup.jdt17.spring.dasar.exam.service.SalesMotor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SalesConfiguration {
    @Bean
    @Qualifier("motor1")
    public Sales salesAndi(){
        return new SalesMotor("Andi", "Zona A");
    }

    @Bean
    @Qualifier("motor2")
    public Sales salesBudi() {
        return new SalesMotor("Budi", "Zona B");
    }

    @Bean
    @Qualifier("motor3")
    public Sales salesCici() {
        return new SalesMotor("Cici", "Zona C");
    }

    @Bean
    @Qualifier("mobil1")
    public Sales salesDedi() {
        return new SalesMobil("Dedi", "Zona D");
    }

    @Bean
    @Qualifier("mobil2")
    public Sales salesEka() {
        return new SalesMobil("Eka", "Zona E");
    }
}
