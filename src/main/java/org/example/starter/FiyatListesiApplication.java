package org.example.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "org.example")
@EntityScan(basePackages = "org.example.model")
@EnableJpaRepositories(basePackages = "org.example.repository")
public class FiyatListesiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FiyatListesiApplication.class, args);
    }

}
