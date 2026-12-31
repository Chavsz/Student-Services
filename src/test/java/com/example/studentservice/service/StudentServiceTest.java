package com.example.studentservice.service;

import com.example.studentservice.model.Student;
import com.example.studentservice.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.doNothing;

public class StudentServiceTest {

  @Mock
  private StudentRepository studentRepository;

  @InjectMocks
  private StudentService studentService;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void testGetAllStudents() {
    // ARRANGE - set up fake data and tell the mock what to return

    Student student1 = new Student("Martin", "Information Technology", 1.00);
    Student student2 = new Student("Mark", "Architect", 1.20);
    List <Student> fakeStudents = Arrays.asList(student1,  student2);

    when(studentRepository.findAll()).thenReturn(fakeStudents);

    // ACT - call the method we're testing
    List <Student> result = studentService.getAllStudents();

    // ASSERT - verify the reuslt is what we expect
    assertEquals(2, result.size());
    assertEquals("Martin", result.get(0).getName());
    assertEquals("Mark", result.get(1).getName());


    //Verify - confirm the repository was actually called
    verify(studentRepository, times(1)).findAll();
  }

  @Test
  void testGetStudentById_Found() {
    //Arrange
    Student student = new Student("Christian", "Marine", 1.00);
    student.setId(1L);

    when(studentRepository.findById(1L)).thenReturn(java.util.Optional.of(student));

    //Act
    Student result = studentService.getStudentById(1L);

    // Assert
    assertNotNull(result);
    assertEquals("Christian", result.getName());
    assertEquals(1L, result.getId());
    verify(studentRepository, times(1)).findById(1L);
  }

  @Test
  void testGetStudentById_NotFound() {
    // Arrange — return empty Optional (student doesn't exist)
    when(studentRepository.findById(99L)).thenReturn(java.util.Optional.empty());

    // Act & Assert — expect RuntimeException
    RuntimeException exception = assertThrows(RuntimeException.class, () -> {
      studentService.getStudentById(99L);
    });

    assertEquals("Student not found with id: 99", exception.getMessage());
    verify(studentRepository, times(1)).findById(99L);
  }

  // Create student
  @Test
  void testCreateStudent() {
    // Arrange
    Student studentToSave = new Student("Maria Santos", "Information Technology",1.00);
    Student savedStudent = new Student("Maria Santos", "Information Technology",1.00);
    savedStudent.setId(1L);

    when(studentRepository.save(studentToSave)).thenReturn(savedStudent);

    // Act
    Student result = studentService.createStudent(studentToSave);

    // Assert
    assertNotNull(result);
    assertEquals(1L, result.getId());
    assertEquals("Maria Santos", result.getName());
    verify(studentRepository, times(1)).save(studentToSave);
  }

  // Update student
  @Test
  void testUpdateStudent() {
    // Arrange - existing student in database
    Student existing = new Student ("Juan Dela Cruz", "Computer Science", 1.5);
    existing.setId(1L);

    // Updated data from the client
    Student updatedData = new Student("Juan Dela Cruz", "Information Technology", 1.5);

    when(studentRepository.findById(1L)).thenReturn(java.util.Optional.of(existing));
    when(studentRepository.save(existing)).thenReturn(existing);

    // Act
    Student result = studentService.updateStudent(1L, updatedData);

    // Assert — verify the fields were updated
    assertEquals("Information Technology", result.getCourse());
    assertEquals(1.5, result.getGrade());
    verify(studentRepository, times(1)).findById(1L);
    verify(studentRepository, times(1)).save(existing);
  }

  @Test
  void testDeleteStudent() {
    // Arrange
    Student student = new Student("Juan Dela Cruz", "Computer Science", 1.5);
    student.setId(1L);

    when(studentRepository.findById(1L)).thenReturn(java.util.Optional.of(student));
    doNothing().when(studentRepository).deleteById(1L);

    // Act
    studentService.deleteStudent(1L);

    // Assert — verify both findById and deleteById were called
    verify(studentRepository, times(1)).findById(1L);
    verify(studentRepository, times(1)).deleteById(1L);
  }




}
