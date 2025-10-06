package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.entity.Book;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/book/v1")
public class BookController {

    @Autowired
    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


@PostMapping("/addBook")
public ResponseEntity<ApiResponse<Book>> addBook(@RequestBody Book book) {
    try {
        System.out.println("Book API called!");

        if (book == null || book.getTitle() == null || book.getTitle().isEmpty()) {
            ApiResponse<Book> response = new ApiResponse<>(
                    false,
                    "Book title cannot be empty",
                    null
            );
            return ResponseEntity.badRequest().body(response);
        }

        if (bookService.existsByTitle(book.getTitle())) {
            ApiResponse<Book> response = new ApiResponse<>(
                    false,
                    "Book with title '" + book.getTitle() + "' already exists!",
                    null
            );
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }

        Book savedBook = bookService.addBook(book);

        ApiResponse<Book> response = new ApiResponse<>(
                true,
                "Book added successfully!",
                savedBook
        );
        return ResponseEntity.ok(response);

    } catch (Exception e) {
        e.printStackTrace(); // will print exact error in console
        ApiResponse<Book> response = new ApiResponse<>(
                false,
                "Internal Server Error: " + e.getMessage(),
                null
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}

    @GetMapping("/getBook/{title}")
    public ResponseEntity<ApiResponse<Book>> getBookByTitle(@PathVariable("title") String title) {
        Book book = bookService.getBookByName(title);

        if (book != null) {
            ApiResponse<Book> response = new ApiResponse<>(
                    true,
                    "Book displayed successfully!",
                    book
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<Book> response = new ApiResponse<>(
                    false,
                    "Book with title '" + title + "' not found",
                    null
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }


    @GetMapping("/getListOfBooks")
    public ResponseEntity<ApiResponse<List<Book>>> getListOfBooks(){
     List<Book> bookList= bookService.getAllBooks();
        if (bookList != null && !bookList.isEmpty()) {
            ApiResponse<List<Book>> response = new ApiResponse<List<Book>>(
                    true,
                    "List of Books shown successfully",
                    bookList
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<List<Book>> response = new ApiResponse<>(
                    false,
                    "No books found",
                    null
            );
            return ResponseEntity.status(404).body(response);
        }
    }


@PutMapping("/updateBook")

public ResponseEntity<ApiResponse<Book>> updateBook(@RequestBody Book book) {
    try {
        // Check if book exists
        Optional<Book> existingBook = bookService.getBookById(book.getBookId());

        if (existingBook.isEmpty()) {
            ApiResponse<Book> response = new ApiResponse<>(
                    false,
                    "Book with ID " + book.getBookId() + " not found!",
                    null
            );
            return ResponseEntity.status(404).body(response);
        }

        // Update the book
        Book updatedBook = bookService.updateBook(book);

        ApiResponse<Book> response = new ApiResponse<>(
                true,
                "Book updated successfully!",
                updatedBook
        );
        return ResponseEntity.ok(response);

    } catch (Exception e) {
        ApiResponse<Book> response = new ApiResponse<>(
                false,
                "Failed to update book: " + e.getMessage(),
                null
        );
        return ResponseEntity.status(500).body(response);
    }
}


    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable Long id) {
        try {
            boolean deleted = bookService.deleteBook(id); // service method should return true if deleted, false if not

            if (deleted) {
                ApiResponse<Void> response = new ApiResponse<>(
                        true,
                        "Book deleted successfully!",
                        null
                );
                return ResponseEntity.ok(response);
            } else {
                ApiResponse<Void> response = new ApiResponse<>(
                        false,
                        "Book not found with id: " + id,
                        null
                );
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            ApiResponse<Void> response = new ApiResponse<>(
                    false,
                    "Failed to delete book: " + e.getMessage(),
                    null
            );
            return ResponseEntity.status(500).body(response);
        }
    }
}







