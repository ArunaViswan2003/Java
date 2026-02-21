package com.capstone.librarymanagement.service;

import com.capstone.librarymanagement.DTO.AuthorRequestDto;
import com.capstone.librarymanagement.DTO.AuthorResponseDto;
import com.capstone.librarymanagement.model.Author;
import com.capstone.librarymanagement.model.Book;

import java.util.List;
import java.util.Optional;

public interface AuthorService {
    public Author createAuthor(AuthorRequestDto authorRequestDto);
    public Author updateAuthor(Long authorId,AuthorResponseDto authorResponseDto);
    public List<Author> listAuthor();
    public void deleteAuthor(Long id);
    public List<Author> getAllAuthors();
    public Author getAuthorById(Long authorId);
    public List<Book> getBooksByAuthor(Long authorId);
}
