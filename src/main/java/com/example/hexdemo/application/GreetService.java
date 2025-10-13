package com.example.hexdemo.application;

import com.example.hexdemo.application.port.in.GreetUseCase;
import com.example.hexdemo.application.port.out.GreetingTemplatePort;
import org.springframework.stereotype.Service;

@Service
public class GreetService implements GreetUseCase {
    private final GreetingTemplatePort templatePort;

    public GreetService(GreetingTemplatePort templatePort) {
        this.templatePort = templatePort;
    }

    @Override
    public String greet(String name) {
        String template = templatePort.loadTemplate();
        String safeName = (name == null || name.isBlank()) ? "World" : name;
        return template.replace("{name}", safeName);
    }
}


