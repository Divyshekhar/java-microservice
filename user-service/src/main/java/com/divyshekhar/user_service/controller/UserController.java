package com.divyshekhar.user_service.controller;

import com.divyshekhar.user_service.entity.User;
import com.divyshekhar.user_service.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepo repo;

    public UserController(UserRepo repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<User> create(@RequestBody User u){
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(u));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> get(@PathVariable Long id){
        return repo.findById(id).map(ResponseEntity :: ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<User> list(){
        return repo.findAll();
    }



}
