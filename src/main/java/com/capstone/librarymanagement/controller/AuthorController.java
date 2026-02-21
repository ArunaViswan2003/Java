package com.capstone.librarymanagement.controller;
import com.capstone.librarymanagement.DTO.AuthorRequestDto;
import com.capstone.librarymanagement.DTO.AuthorResponseDto;;
import com.capstone.librarymanagement.Exception.AuthorHasLinkedBooksException;
import com.capstone.librarymanagement.Exception.AuthorNotFoundException;
import com.capstone.librarymanagement.model.Author;
import com.capstone.librarymanagement.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/authors")
public class AuthorController {
    @Autowired
    private AuthorService authorService;

    @PostMapping
    public ResponseEntity<?> createAuthor(@RequestBody AuthorRequestDto authorRequestDto) {
        try {
            return ResponseEntity.status(201).body(authorService.createAuthor(authorRequestDto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(409).body(e.getMessage());
        }
    }

    @GetMapping
    public List<Author> getAllAuthors() {
        return authorService.getAllAuthors();
    }


    @GetMapping("/{authorId}")
    public Author getAuthorById(@PathVariable Long authorId) {
        return authorService.getAuthorById(authorId);
    }

    @PatchMapping("/authorId/{authorId}")
    public ResponseEntity<?> updateAuthor(
            @PathVariable("authorId") Long authorId,
            @RequestBody AuthorResponseDto dto
    ) {
        try {
            return ResponseEntity.ok(authorService.updateAuthor(authorId, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(409).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAuthor(@PathVariable Long id) {
        try {
            authorService.deleteAuthor(id);
            return ResponseEntity.ok(Map.of("message", "Author deleted successfully"));
        } catch (AuthorHasLinkedBooksException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", e.getMessage()));
        } catch (AuthorNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
        }
    }



}





