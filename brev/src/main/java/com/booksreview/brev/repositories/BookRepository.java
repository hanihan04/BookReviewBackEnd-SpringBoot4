package com.booksreview.brev.repositories;

import com.booksreview.brev.models.Book;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    @Transactional
    void deleteByTitleAndWriter(String title, String writer);

    Optional<Book> findByTitleAndWriter(String title, String writer);
}
