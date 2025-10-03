package com.smartinventory.service;

import com.smartinventory.model.User;
import com.smartinventory.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User save(User u) { return repo.save(u); }
    public List<User> findAll() { return repo.findAll(); }
    public User findByUsername(String username) { return repo.findByUsername(username); }
}
