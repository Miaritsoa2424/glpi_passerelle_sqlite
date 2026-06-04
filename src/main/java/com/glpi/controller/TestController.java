package com.glpi.controller;

import com.glpi.entity.User;
import com.glpi.repository.UserRepository;
import com.glpi.repository.UwserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TestController {

    private final UwserRepository repo;
    @Autowired
    private UserRepository userRepo;

    public TestController(UwserRepository repo) {
        this.repo = repo;
    }

    // Test 1 : vérifier connexion DB
    @GetMapping("/db")
    public String testDatabase() {
        int count = repo.countUsers();
        return "Connexion OK - Users en base = " + count;
    }

    // Test 2 : voir les données
    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepo.findAll();
    }
}