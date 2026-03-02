package com.example.UniManagement.controller;

import com.example.UniManagement.dto.DepartmentDTO;
import com.example.UniManagement.dto.StudentDTO;
import com.example.UniManagement.entities.Course;
import com.example.UniManagement.entities.Department;
import com.example.UniManagement.entities.Student;
import com.example.UniManagement.repositories.DepartmentRepository;
import com.example.UniManagement.service.DepartmentService;
import com.fasterxml.jackson.core.type.TypeReference;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class DepartmentController {

    @Autowired
    DepartmentService departmentService;

    @Autowired
    DepartmentRepository departmentRepository;



    @GetMapping("/departments/naive")
    public List<DepartmentDTO> getDepartmentsNaive() {
        return departmentService.getDepartmentsNaive();
    }

    @GetMapping("/departments/DTO")
    public List<DepartmentDTO> getDepartmentsDTOProjection()
    {
        return departmentService.getDepartmentsDTOProjection();
    }

    @PostMapping("/load")
    public String loadDepartmentsFromFile() {
        departmentService.loadDepartmentsFromFile();
        return "Data loaded via SQL successfully.";
    }

}



