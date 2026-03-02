package com.example.UniManagement.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Department {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    String name;

    @OneToMany(mappedBy = "department" , fetch = FetchType.LAZY, cascade=CascadeType.ALL)
    List<Student> Students;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Department)) return false;
        Department other = (Department) o;
        return Objects.equals(id, other.id); // only ID or immutable fields
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // exclude students
    }
}
