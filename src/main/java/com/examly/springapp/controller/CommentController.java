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

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentServiceImpl;

@RequestMapping("/api/comments")
@RestController
public class CommentController {
    @Autowired
    CommentServiceImpl service;
    @PostMapping("")
    public ResponseEntity<Comment> addComment(@RequestBody Comment comment)
    {
        Comment c=service.storeComment(comment);
        return ResponseEntity.status(HttpStatus.CREATED).body(c);
    }
    @GetMapping("")
    public ResponseEntity<List<Comment>> getComments()
    {
        List<Comment> c=service.getAllComments();
        return ResponseEntity.status(HttpStatus.OK).body(c);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentId(@PathVariable Long id)
    {
        Comment c=service.getCommentById(id);
        return ResponseEntity.status(HttpStatus.OK).body(c);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateCommentId(@PathVariable Long id,@RequestBody Comment comment)
    {
        Comment c=service.updateCommentById(id, comment);
        return ResponseEntity.status(HttpStatus.OK).body(c);
    }
}
