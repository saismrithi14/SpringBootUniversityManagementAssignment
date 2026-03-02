package com.example.UniManagement.repositories;

import com.example.UniManagement.dto.StudentDTO;
import com.example.UniManagement.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query("""
SELECT new com.example.UniManagement.dto.StudentDTO(
    s.name,COUNT(c),s.department.name )
FROM Student s
LEFT JOIN s.courses c
GROUP BY s.name, s.department.name
""")
    List<StudentDTO> findAllStudentsWithCourseCount();
}
