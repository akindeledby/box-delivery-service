package dev.akindeleadebayo.box_delivery_service.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Box Delivery Service is running 🚀";
    }
}