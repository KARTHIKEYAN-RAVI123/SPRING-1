package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl {
    @Autowired
    DepartmentRepository repo;
    public Department storeDepartment(Department department)
    {
        repo.save(department);
        return department;
    }
    public List<Department> getAllDepartments()
    {
        return repo.findAll();
    }
    public Department getDepartmentById(Long id)
    {
        return repo.findById(id).get();
    }
    public Department updateDepartmentById(Long id,Department department)
    {
        department.setDepartmentId(id);
        return repo.save(department);
    }
    public Page<Department> getDepartmentWithPage(int pageNumber,int pageSize)
    {
        Pageable pageable=PageRequest.of(pageNumber,pageSize);
        return repo.findAll(pageable);
    }
}
