package com.fidelity.demo.hello_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public MessageResponse hello() {
        return new MessageResponse("Hello Fidelity");
    }

    public static record MessageResponse(String message) {
    }
}
