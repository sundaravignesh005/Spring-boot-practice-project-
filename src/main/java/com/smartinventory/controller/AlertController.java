package com.smartinventory.controller;

import com.smartinventory.model.Alert;
import com.smartinventory.service.AlertService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {
    private final AlertService service;

    public AlertController(AlertService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Alert> add(@RequestBody Alert a) {
        return ResponseEntity.ok(service.save(a));
    }

    @GetMapping
    public ResponseEntity<List<Alert>> all() {
        return ResponseEntity.ok(service.findAll());
    }
}
