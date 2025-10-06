package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Book;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//@EnableJpaRepositories
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

boolean existsByTitle(String title);

    @Query(value = "SELECT CASE WHEN COUNT(*) > 0 THEN TRUE ELSE FALSE END FROM book_table WHERE \"book_Id\" = ?1", nativeQuery = true)
    boolean existsByBookId(Long bookId);

    @Query(value = "SELECT * FROM book_table WHERE \"book_Id\" = ?1", nativeQuery = true)
    Optional<Book> findByBookId(Long bookId);



    Optional<Book> findByTitle(String title);

}
