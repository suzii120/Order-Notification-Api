package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
    @GetMapping("/ping")
    public String ping() {
        return "OK";
    }
    
    @GetMapping("/order")
    public String placeOrder(@RequestParam(defaultValue = "email") String type) {
        NotificationService notification = switch (type.toLowerCase()) {
            case "sms" -> new SmsService();
            case "popup" -> new PopUpNotificationService();
            default -> new EmailService();
        };

        OrderService order = new OrderService(notification);
        order.placeOrder();

        return "Order placed! (" + type.toUpperCase() + " notification sent)";
    }
}
