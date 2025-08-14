package org.example.management_api.repository;

import org.example.management_api.model.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface BookRepository extends JpaRepository<Books, Long> {
    List<Books> findByTitle(String title);
    List<Books> findByAuthor(String author);
}
