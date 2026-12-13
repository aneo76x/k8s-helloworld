package com.example.helloworld;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/")
    public Map<String, Object> hello() {
        Integer dbCheck = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
        return Map.of(
                "message", "Hello World from Kubernetes!",
                "databaseConnected", dbCheck != null && dbCheck == 1
        );
    }
}
