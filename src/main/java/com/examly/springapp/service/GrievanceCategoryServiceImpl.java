package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.DepartmentRepository;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl {
    @Autowired
    GrievanceCategoryRepository grievancerepo;
    @Autowired
    DepartmentRepository deptrepo;
    public GrievanceCategory storeGrievanceCategory(GrievanceCategory grievanceCategory)
    {
        Department d=deptrepo.findById(grievanceCategory.getDepartment().getDepartmentId()).orElse(null);
        grievanceCategory.setDepartment(d);
        grievancerepo.save(grievanceCategory);
        return grievanceCategory;
    }
    public List<GrievanceCategory> getAllGrievanceCategories()
    {
        return grievancerepo.findAll();
    }
    public GrievanceCategory getGrievanceCategoryById(Long id)
    {
        return grievancerepo.findById(id).get();
    }
    public GrievanceCategory updateGrievanceCategoryById(Long id,GrievanceCategory grievanceCategory)
    {
        grievanceCategory.setCategoryId(id);
        return grievancerepo.save(grievanceCategory);
    }
    public List<GrievanceCategory> searchGrievanceCategoryByQuery(String query)
    {
        return grievancerepo.searchGrievanceCategory(query);
    }
}
