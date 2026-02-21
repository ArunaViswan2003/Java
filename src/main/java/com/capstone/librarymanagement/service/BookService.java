package com.capstone.librarymanagement.service;

import com.capstone.librarymanagement.DTO.BookRequestDto;
import com.capstone.librarymanagement.DTO.BookResponseDto;

import com.capstone.librarymanagement.model.Book;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface BookService {
    public  Book createBook(BookRequestDto bookDto);
    public Book updateBook(Long id, BookResponseDto bookResponseDto);
    public Optional<Book> findBookId(Long id);
    public List<Book> listBooks();
    public void deleteBook(Long id);
    public Book addAuthorToBook(Long bookId,Long authorId);
    public Page<Book> searchBooks(String query, String isbn, String author, List<String> categories, Boolean available, int page, int pageSize, String sortBy);

    public List<String> getAllCategories();

    public Optional<Book> findById(Long id);
}
