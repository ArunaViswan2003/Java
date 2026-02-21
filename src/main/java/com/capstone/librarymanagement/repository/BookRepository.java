package com.capstone.librarymanagement.repository;

import com.capstone.librarymanagement.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book,Long>{

Optional<Book> findByIsbn(String isbn);
List<Book> findByAuthors_Id(Long authorId);

    Page<Book> findAll(Specification<Book> specification, Pageable pageable);
}
