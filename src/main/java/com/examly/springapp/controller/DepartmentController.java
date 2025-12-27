package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentServiceImpl;

@RequestMapping("/api/departments")
@RestController
public class DepartmentController {
    @Autowired
    DepartmentServiceImpl service;
    @PostMapping("")
    public ResponseEntity<Department> addDepartment(@RequestBody Department department)
    {
        Department d=service.storeDepartment(department);
        return ResponseEntity.status(HttpStatus.CREATED).body(d);
    }
    @GetMapping("")
    public ResponseEntity<List<Department>> getDepartments()
    {
        List<Department> d=service.getAllDepartments();
        return ResponseEntity.status(HttpStatus.OK).body(d);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentId(@PathVariable Long id)
    {
        Department d=service.getDepartmentById(id);
        return ResponseEntity.status(HttpStatus.OK).body(d);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartmentId(@PathVariable Long id,@RequestBody Department department)
    {
        Department d=service.updateDepartmentById(id, department);
        return ResponseEntity.status(HttpStatus.OK).body(d);
    }
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Department>> getDepartmentPage(@PathVariable int pageNumber,@PathVariable int pageSize)
    {
        Page<Department> d=service.getDepartmentWithPage(pageNumber,pageSize);
        return ResponseEntity.status(HttpStatus.OK).body(d);
    }
}
