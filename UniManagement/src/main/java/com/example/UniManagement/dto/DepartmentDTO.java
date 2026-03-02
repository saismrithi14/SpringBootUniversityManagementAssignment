package com.example.UniManagement.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDTO {

    private String name;
    private List<StudentDTO> students;

}

