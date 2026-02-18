package com.sparta.test0217;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class Test0217Application {

    public static void main(String[] args) {
        SpringApplication.run(Test0217Application.class, args);
    }

}
