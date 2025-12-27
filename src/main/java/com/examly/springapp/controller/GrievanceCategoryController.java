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

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryServiceImpl;

@RequestMapping("/api/grievance-categories")
@RestController
public class GrievanceCategoryController {
    @Autowired
    GrievanceCategoryServiceImpl service;
    @PostMapping("")
    public ResponseEntity<GrievanceCategory> addGrievanceCategory(@RequestBody GrievanceCategory grievanceCategory)
    {
        GrievanceCategory g=service.storeGrievanceCategory(grievanceCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(g);
    }
    @GetMapping("")
    public ResponseEntity<List<GrievanceCategory>> getGrievanceCategories()
    {
        List<GrievanceCategory> g=service.getAllGrievanceCategories();
        return ResponseEntity.status(HttpStatus.OK).body(g);
    }
    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getGrievanceCategoryId(@PathVariable Long id)
    {
        GrievanceCategory g=service.getGrievanceCategoryById(id);
        return ResponseEntity.status(HttpStatus.OK).body(g);
    }
    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateGrievanceCategoryId(@PathVariable Long id,@RequestBody GrievanceCategory grievanceCategory)
    {
        GrievanceCategory g=service.updateGrievanceCategoryById(id, grievanceCategory);
        return ResponseEntity.status(HttpStatus.OK).body(g);
    }
    @GetMapping("/search/{query}")
    public ResponseEntity<List<GrievanceCategory>> searchGrievanceCategoryQuery(@PathVariable String query)
    {
        List<GrievanceCategory> g=service.searchGrievanceCategoryByQuery(query);
        return ResponseEntity.status(HttpStatus.OK).body(g);
    }
}
