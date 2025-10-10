package org.example.web.config;

import org.example.add2num.MyBigNumber;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public MyBigNumber myBigNumber() {
        return new MyBigNumber();
    }
}