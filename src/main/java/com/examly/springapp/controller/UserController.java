package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserServiceImpl;

@RequestMapping("/api/users")
@RestController
public class UserController {
    @Autowired
    UserServiceImpl service;
   @PostMapping("")
   public ResponseEntity<User> addUser(@RequestBody User user)
   {
    User u=service.storeUser(user);
    return ResponseEntity.status(HttpStatus.CREATED).body(u);
   }
   @GetMapping("")
   public ResponseEntity<List<User>> getUsers()
   {
    List<User> u=service.getAllUsers();
    return ResponseEntity.status(HttpStatus.OK).body(u);
   }
   @GetMapping("/{id}")
   public ResponseEntity<User> getUserId(@PathVariable Long id)
   {
    User u=service.getUserById(id);
    return ResponseEntity.status(HttpStatus.OK).body(u);
   }
   @PutMapping("/{id}")
   public ResponseEntity<User> updateUserId(@PathVariable Long id,@RequestBody User user)
   {
    User u=service.updateUserById(id, user);
    return ResponseEntity.status(HttpStatus.OK).body(u);
   }
}
