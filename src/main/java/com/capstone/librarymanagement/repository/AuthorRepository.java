package com.capstone.librarymanagement.repository;

import com.capstone.librarymanagement.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author,Long> {
Optional<Author> findByAuthorId(Long authorId);

}
