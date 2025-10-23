package com.users.servicephotos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.users.servicephotos.client")
public class ServicephotosApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServicephotosApplication.class, args);
    }

}
