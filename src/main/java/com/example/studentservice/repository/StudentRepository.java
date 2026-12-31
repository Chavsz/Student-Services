package com.example.studentservice.repository;

import com.example.studentservice.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
  // That's it! Spring Data JPa generate all CRUD methods for you:
  // findAll(), findById(), save(), deleteById(), count(), existById()

  // Find all students with exact name
  List<Student> findByName (String name);

  List<Student> findByCourse (String name);

  List <Student> findByNameContaining(String keyword);

  List <Student> findByGradeLessThan(Double grade);

  List <Student> findByGradeGreaterThan(Double grade);

  long countByCourse(String course);
}
