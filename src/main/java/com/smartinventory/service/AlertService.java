package com.smartinventory.service;

import com.smartinventory.model.Alert;
import com.smartinventory.repository.AlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {
    private final AlertRepository repo;

    public AlertService(AlertRepository repo) {
        this.repo = repo;
    }

    public Alert save(Alert a) { return repo.save(a); }
    public List<Alert> findAll() { return repo.findAll(); }
}
