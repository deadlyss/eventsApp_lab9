package org.example.eventsapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InstanceController {
    @GetMapping("/instance")
    public String getInstance() {
        return System.getenv("HOSTNAME");
    }
}
