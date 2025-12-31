package com.example.schoolsystem.controller;

import com.example.schoolsystem.entity.Department;
import com.example.schoolsystem.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;


    @GetMapping("/list")
    public String list(Model model) {
        List<Department> departments = departmentService.findAll();
        model.addAttribute("departments", departments);
        return "department/list";
    }

    @GetMapping("/add")
    public String addForm() {
        return "department/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Department department) {
        departmentService.save(department);
        return "redirect:/department/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        Department department = departmentService.findById(id);
        model.addAttribute("department", department);
        return "department/edit";
    }

    @PostMapping("/edit")
    public String edit(@ModelAttribute Department department) {
        departmentService.update(department);
        return "redirect:/department/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        departmentService.deleteById(id);
        return "redirect:/department/list";
    }
}