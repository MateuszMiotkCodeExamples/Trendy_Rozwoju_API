package com.example.hexdemo.adapters.web;

import com.example.hexdemo.application.port.in.GreetUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {
    private final GreetUseCase greetUseCase;

    public GreetingController(GreetUseCase greetUseCase) {
        this.greetUseCase = greetUseCase;
    }

    @GetMapping("/greet")
    public String greet(@RequestParam(name = "name", required = false) String name) {
        return greetUseCase.greet(name);
    }
}


