package com.examly.springapp.service;

import static org.mockito.ArgumentMatchers.nullable;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.DepartmentRepository;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserServiceImpl {
    @Autowired
    UserRepository userrepo;
    @Autowired
    DepartmentRepository deptrepo;
    public User storeUser(User user)
    {
        if(user.getDepartment()!=null && user.getDepartment().getDepartmentId()!=null)
        {
        Department d=deptrepo.findById(user.getDepartment().getDepartmentId()).orElse(null);
        user.setDepartment(d);
        }
        else{
            user.setDepartment(null);
        }
        userrepo.save(user);
        return user;
    }
    public List<User> getAllUsers()
    {
        return userrepo.findAll();
    }
    public User getUserById(Long id)
    {
        return userrepo.findById(id).get();
    }
    public User updateUserById(Long id,User user)
    {
        user.setUserId(id);
        return userrepo.save(user);
    }
}
