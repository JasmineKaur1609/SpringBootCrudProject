package com.example.demo.service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public boolean existsByTitle(String title) {
        return bookRepository.existsByTitle(title);
    }

    public Book getBookByName(String title) {
        return bookRepository.findByTitle(title).orElse(null);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book updateBook(Book book) {
        if (bookRepository.existsById(book.getBookId())) {
            return bookRepository.save(book);
        }
        throw new RuntimeException("Book not found with id: " + book.getBookId());
    }

    public boolean deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public String addThreeBooks() {
        Book book1 = new Book();
        book1.setTitle("The Alchemist");
        book1.setGenre("Fiction");
        book1.setAuthor("Paulo Coelho");

        Book book2 = new Book();
        book2.setTitle("Atomic Habits");
        book2.setGenre("Self-Help");
        book2.setAuthor("James Clear");

        Book book3 = new Book();
        book3.setTitle("Harry Potter");
        book3.setGenre("Fantasy");
        book3.setAuthor("J.K. Rowling");

        // Save all 3 books
        bookRepository.save(book1);
        bookRepository.save(book2);
        bookRepository.save(book3);

        return "books added successfully!";
    }


}




   

//        public Optional<Book> getBookById(Long id) {
//            return bookRepository.findById(Math.toIntExact(id));
//        }
//
//        // Update
//        public Book updateBook(Book book) {
//            if (bookRepository.existsById(book.getId())) {
//                return bookRepository.save(book);
//            } else {
//                throw new RuntimeException("Book not found with id: " + book.getId());
//            }
//        }
//
//        // Delete
//        public boolean deleteBook(Long id) {
//            if (bookRepository.existsById(Math.toIntExact(id))) {
//                bookRepository.deleteById(Math.toIntExact(id));
//                return true;
//            }
//            return false;
//        }
//    }
//}
