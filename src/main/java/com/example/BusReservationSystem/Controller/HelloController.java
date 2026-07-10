package com.example.BusReservationSystem.Controller;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public  String data(HttpServletRequest request)
    {
        return "Welcome To Java" +request.getSession().getId();

    }

}
