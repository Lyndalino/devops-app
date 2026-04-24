package com.devops.devops_app;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class DevopsAppApplication {

    @GetMapping("/")
    public String home() {
        return "Hello DevOps!";
    }

    public static void main(String[] args) {
        SpringApplication.run(DevopsAppApplication.class, args);
    }
}
