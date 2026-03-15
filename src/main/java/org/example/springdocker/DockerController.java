package org.example.springdocker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DockerController {
    @GetMapping("/demo")
    public String demoEndPoint(){
        return "Hello from docker";
    }
}
