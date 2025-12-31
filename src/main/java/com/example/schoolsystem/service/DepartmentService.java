package com.example.schoolsystem.service;

import com.example.schoolsystem.entity.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> findAll();
    Department findById(Integer id);
    void save(Department department);
    void update(Department department);
    void deleteById(Integer id);
}