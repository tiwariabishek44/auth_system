 // File: src/main/java/com/authsystem/controller/MessageController.java
// Purpose: Provides a simple REST endpoint to receive and return a message via a POST request.
// This controller is publicly accessible (no authentication required) for testing purposes.

package com.example.authsystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    // get mapping
    @GetMapping
    public ResponseEntity<Map<String, String>> getMessage() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Hello, World!");
        return ResponseEntity.ok(response);
    }
}
