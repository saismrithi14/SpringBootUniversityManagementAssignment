package com.example.UniManagement.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    String name;

    @ManyToOne
    Department department;

    @OneToMany(mappedBy = "student" , fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    List<Course> courses;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student other = (Student) o;
        return Objects.equals(id, other.id); // only ID or immutable fields
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // exclude department
    }
}
