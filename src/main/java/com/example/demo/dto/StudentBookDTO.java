package com.example.demo.dto;

import com.example.demo.entity.Book;
import com.example.demo.entity.Student;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Data
public class StudentBookDTO {
    @JsonProperty("student_id")
    private Long studentId;
    private String name ;
    private Long dob;
    private Long joindate;

    @JsonProperty("book_Id")
    private Long bookId;
    private String title;
    private String author;
    private String genre;


//    public Long getBookId() {
//        return this.bookId;
//    }
//
//    public void setBookId(Long bookId) {
//        this.bookId = bookId;
//    }
public String getName() {
    return name; }
    public Long getDob() {
    return dob; }
    public Long getJoindate() {
    return joindate; }
    public Long getBookId() {
    return bookId; }

    // Setters
    public void setName(String name) {
    this.name = name; }
    public void setDob(Long dob) {
    this.dob = dob; }
    public void setJoindate(Long joindate) {
    this.joindate = joindate; }
    public void setBookId(Long bookId) {
    this.bookId = bookId; }


    public void setBookTitle(String title) {
        this.title = title;
    }

    public void setBookAuthor(String author) {
        this.author = author;
    }


    public Long getStudentById() {
        return this.studentId;

    }
}








