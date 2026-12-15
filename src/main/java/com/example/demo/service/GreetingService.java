package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String getGreeting() {
          return "Hello! 😊 How are you?";
    }
}
