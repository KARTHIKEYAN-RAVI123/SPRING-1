package com.examly.springapp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

@Service
public class GrievanceServiceImpl {
    @Autowired
    GrievanceRepository repo;
    public Grievance storeGrievance(Grievance grievance)
    {
        repo.save(grievance);
        return grievance;
    }
    public Optional<Grievance> getGrievanceById(Long id)
    {
        return repo.findById(id);
    }
}
