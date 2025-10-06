package com.example.demo.controller;

import com.example.demo.dto.StudentBookDTO;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

import java.util.List;


@RestController
@RequestMapping("/records/v1")

public class StudentController {

    @Autowired
    private StudentService studentService;
    @Autowired
    private StudentRepository studentRepository;

    public StudentController(StudentService studentService, StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        this.studentService = studentService;
    }


@PostMapping("/createStudent")


    public ResponseEntity<String> createStudentWithBook(@RequestBody StudentBookDTO dto) {
      System.out.println("Received bookId: " + dto.getBookId());
        String savedStudent = studentService.createStudentWithBook(dto);
        return ResponseEntity.ok(savedStudent);

    }

    @GetMapping("/getListOfStudents")
    public ResponseEntity<List<Student>> getAllStudents() {

        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }
    @PutMapping("/updateStudent")
    public ResponseEntity<Map<String, Object>> updateStudent(@RequestBody StudentBookDTO dto) {
        Map<String, Object> response = new HashMap<>();

        try {
            // Validate student ID
            if (dto.getStudentById() == null) {
                response.put("status", false);
                response.put("message", "Student ID is required");
                return ResponseEntity.badRequest().body(response);
            }

            // Fetch existing student
            Student existingStudent = studentService.getStudentById(dto.getStudentById())
                    .orElseThrow(() -> new RuntimeException("Student not found"));

            // Optional: Validate book ID exists
            if (dto.getBookId() != null && studentService.bookExists(dto.getBookId())) {
                response.put("status", false);
                response.put("message", "Book not found");
                return ResponseEntity.badRequest().body(response);
            }

            // Update fields
            existingStudent.setName(dto.getName());
            existingStudent.setDob(dto.getDob());
            existingStudent.setJoindate(dto.getJoindate());
            existingStudent.setBookId(dto.getBookId());

            // Save updated student
            Student updatedStudent = studentService.updateStudent(existingStudent);

            response.put("status", true);
            response.put("message", "Student updated successfully");
            response.put("data", updatedStudent);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getStudentWithBook(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            StudentBookDTO dto = studentService.getStudentWithBook(id);
            response.put("status", true);
            response.put("message", "Student fetched successfully");
            response.put("data", dto);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(404).body(response);
        }
    }
    @DeleteMapping("/deleteStudent{id}")
    public ResponseEntity<Boolean> deleteStudent(@PathVariable Long id) {
        boolean deletedStudent = studentService.deletedStudent(id);
        return ResponseEntity.ok(deletedStudent);
    }

    }



