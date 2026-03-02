package com.example.UniManagement.dto;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class StudentDTO {

    private String name;
    private Long courseCount;
    private String departmentName;

}