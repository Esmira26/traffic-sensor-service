package com.example.trafficsensorservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class TrafficSensorServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TrafficSensorServiceApplication.class, args);
    }

}
