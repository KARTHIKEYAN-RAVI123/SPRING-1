package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceServiceImpl;

@RequestMapping("/api/grievances")
@RestController
public class GrievanceController {
    @Autowired
    GrievanceServiceImpl service;
    @PostMapping("")
    public ResponseEntity<Grievance> addGrievance(@RequestBody Grievance grievance)
    {
        try{
        Grievance g=service.storeGrievance(grievance);
        return ResponseEntity.status(HttpStatus.CREATED).body(g);
        }catch(Exception obj)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    @GetMapping("")
    public ResponseEntity<List<Grievance>> getAllGrievances()
    {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getGrievanceId(@PathVariable Long id)
    {
        Optional<Grievance> g=service.getGrievanceById(id);
        if(g.isPresent()){
            return ResponseEntity.status(HttpStatus.OK).body(g);
        }else
        {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Grievance not found");
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(@PathVariable int id)
    {
        return null;
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Grievance> deleteGrievance(@PathVariable int id)
    {
        return null;
    }
}
    