package com.example.demo.service;

//import com.example.demo.dto.StudentBookDTO;
//import com.example.demo.entity.Book;
import com.example.demo.dto.StudentBookDTO;
import com.example.demo.entity.Book;
import com.example.demo.entity.Student;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private BookRepository bookRepository;

    public String createStudentWithBook(StudentBookDTO dto) {

        if (dto.getBookId() == null) {
            return "Error:BookId cannot be null.";
        }
//        boolean exists = bookRepository.existsByBookId(dto.getBookId());
//
//        if (!exists) {
//            return "Error: Book with ID " + dto.getBookId() + " does not exist.";
//        }
        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Book with ID " + dto.getBookId() + " does not exist."));

        Student s1 = new Student();
        s1.setName(dto.getName());
        s1.setDob(dto.getDob());
        s1.setJoindate(dto.getJoindate());
        s1.setBookId(dto.getBookId());
        studentRepository.save(s1);
        return "saved student with Book Id " + dto.getBookId();
    }


    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


    public Optional<Student> getStudentById(Long studentId) {
        return studentRepository.findById(studentId);
    }

    public Student updateStudent(Student student) {
        // Optional: Check if book exists before assigning
        if (student.getBookId() != null && bookExists(student.getBookId())) {
            throw new RuntimeException("Book with ID " + student.getBookId() + " does not exist");
        }

        // Save updated student
        return studentRepository.save(student);
    }

    // Check if book exists
    public boolean bookExists(Long bookId) {
        return !bookRepository.existsById(bookId);
    }
    //delete student
    public boolean deletedStudent(Long studentId) {
        if (studentRepository.existsById(studentId)) {
            studentRepository.deleteById(studentId);
            return true;
        }
        return false;
    }


    public StudentBookDTO getStudentWithBook(Long studentId) {

        Optional<Student> studentOptional = studentRepository.findById(studentId);
        if(studentOptional.isEmpty()){
            throw new RuntimeException("Student id doesn't exists");
        }
        Student student= studentOptional.get();
        StudentBookDTO studentBookDTO = new StudentBookDTO();
        studentBookDTO.setStudentId(studentId);
        studentBookDTO.setName(student.getName());
        studentBookDTO.setJoindate(student.getJoindate());
        studentBookDTO.setDob(student.getDob());
        studentBookDTO.setBookId(student.getBookId());

        Optional<Book> bookOptional= bookRepository.findByBookId(student.getBookId());
        if(bookOptional.isEmpty()){
            throw new RuntimeException("book id not found");
        }
        studentBookDTO.setBookAuthor(bookOptional.get().getAuthor());
        studentBookDTO.setBookTitle(bookOptional.get().getTitle());
        studentBookDTO.setGenre(bookOptional.get().getGenre());

            return studentBookDTO;

    }
}






