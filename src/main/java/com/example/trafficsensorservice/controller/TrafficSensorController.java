package com.example.trafficsensorservice.controller;

import com.example.trafficsensorservice.model.Traffic;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class TrafficSensorController {

    @GetMapping("/cars")
    public Traffic cars(HttpServletRequest request){
        int portt = request.getLocalPort();

        int carCount = new Random().nextInt(10);
        return new Traffic(portt,carCount, "bmw");
    }
}
