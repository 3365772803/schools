package com.example.schoolsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PageController {

    /**
     * 访问网站根路径，重定向到院系列表页
     */
    @GetMapping("/")
    public String index() {
        // "redirect:" 表示重定向到另一个请求路径
        return "redirect:/departments/list";
    }

    /**
     * 显示院系列表页面
     */

    @GetMapping("/departments/list")
    public String listDepartments() {
        // 返回 "department_list"，Spring Boot会根据 application.properties 中的配置
        // 自动查找 /WEB-INF/views/add.html 文件
        return "department_list";
    }

    /**
     * 显示新增院系的表单页面
     */
    @GetMapping("/departments/new")
    public String newDepartment() {
        return "department_form";
    }

    /**
     * 显示编辑院系的表单页面
     * @param id 要编辑的院系ID
     */
    @GetMapping("/departments/edit/{id}")
    public String editDepartment(@PathVariable Integer id) {
        // 我们将在JSP页面中通过AJAX获取这个ID对应的院系信息，所以这里暂时不需要传递模型数据
        return "department_form";
    }
}