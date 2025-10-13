package com.example.hexdemo.adapters.persistence;

import com.example.hexdemo.application.port.out.GreetingTemplatePort;
import org.springframework.stereotype.Component;

@Component
public class InMemoryGreetingAdapter implements GreetingTemplatePort {
    @Override
    public String loadTemplate() {
        return "Hello, {name}!";
    }
}


