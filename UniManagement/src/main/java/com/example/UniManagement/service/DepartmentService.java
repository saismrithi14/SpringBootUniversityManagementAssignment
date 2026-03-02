package com.example.UniManagement.service;

import com.example.UniManagement.dto.DepartmentDTO;
import com.example.UniManagement.dto.StudentDTO;
import com.example.UniManagement.entities.Department;
import com.example.UniManagement.entities.Student;
import com.example.UniManagement.repositories.DepartmentRepository;
import com.example.UniManagement.repositories.StudentRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Service;
import org.springframework.core.io.ClassPathResource;

import javax.sql.DataSource;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

@Service

public class DepartmentService {
    @Autowired
    DepartmentRepository departmentRepository;

    @Autowired
    StudentRepository studentRepository;

    @Autowired
    private DataSource dataSource;

    @Autowired
    ObjectMapper objectMapper;

public List<DepartmentDTO> getDepartmentsNaive()
{
    List<Department> departments = departmentRepository.findAll();
    List<DepartmentDTO> departmentDTOS = departments.stream().map(this::mapToDepartmentDTO).toList();
    return departmentDTOS;

}

private DepartmentDTO mapToDepartmentDTO(Department department)
{
    DepartmentDTO dto = new DepartmentDTO();
    dto.setName(department.getName());
    dto.setStudents(department.getStudents().stream().map(this::mapToStudentDTO).toList());
    return dto;

}

private StudentDTO mapToStudentDTO(Student student)
{
    StudentDTO dto = new StudentDTO();
    dto.setName(student.getName());
    dto.setCourseCount(Long.valueOf(student.getCourses().size()));
    dto.setDepartmentName(student.getDepartment().getName());
    return dto;
}


public List<DepartmentDTO> getDepartmentsDTOProjection()
{
    List<StudentDTO> studentDTOS = studentRepository.findAllStudentsWithCourseCount();
    Map<String, List<StudentDTO>> groupByDepartment = studentDTOS.stream().collect(Collectors.groupingBy(StudentDTO::getDepartmentName));
    List<DepartmentDTO> departments = groupByDepartment.entrySet().stream()
            .map(entry -> new DepartmentDTO(entry.getKey(), entry.getValue()))
            .collect(Collectors.toList());
    return departments;

}

    public void loadDepartmentsFromFile() {
        try {
            ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
            populator.addScript(new ClassPathResource("import.sql"));
            populator.populate(dataSource.getConnection());
        } catch (Exception e) {
            throw new RuntimeException("SQL execution failed: " + e.getMessage());
        }
    }



}


