package com.capstone.librarymanagement.serviceImpl;
import com.capstone.librarymanagement.DTO.BookRequestDto;
import com.capstone.librarymanagement.DTO.BookResponseDto;
import com.capstone.librarymanagement.Exception.BookHasActiveCopiesException;
import com.capstone.librarymanagement.Exception.BookNotFoundException;
import com.capstone.librarymanagement.model.Author;
import com.capstone.librarymanagement.model.Book;
import com.capstone.librarymanagement.repository.AuthorRepository;
import com.capstone.librarymanagement.repository.BookRepository;
import com.capstone.librarymanagement.repository.specification.BookSpecification;
import com.capstone.librarymanagement.service.BookService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;

    @Override
@Transactional
    public Book createBook(BookRequestDto bookDto) {
        Optional<Book> existingBook = bookRepository.findByIsbn(bookDto.getIsbn());
        if (existingBook.isPresent()) {
            throw new RuntimeException("Book with ISBN " + bookDto.getIsbn() + " already exists!");
        }
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setSubtitle(bookDto.getSubtitle());
        book.setIsbn(bookDto.getIsbn());
        book.setEdition(bookDto.getEdition());
        book.setPublishedYear(bookDto.getPublishedYear());
        book.setLanguage(bookDto.getLanguage());
        book.setCategories(bookDto.getCategories());
        book.setSummary(bookDto.getSummary());
        book.setCoverImageUrl(bookDto.getCoverImageUrl());
        book.setTotalCopies(bookDto.getTotalCopies());
        book.setAvailableCopies(bookDto.getTotalCopies());
        return bookRepository.save(book);
    }

    @Override

    public Book updateBook(Long id, BookResponseDto bookResponseDto) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found"));
        if (bookResponseDto.getLanguage() != null) book.setLanguage(bookResponseDto.getLanguage());
        if (bookResponseDto.getCoverImageUrl() != null) book.setCoverImageUrl(bookResponseDto.getCoverImageUrl());
        if (bookResponseDto.getSummary() != null) book.setSummary(bookResponseDto.getSummary());
        return bookRepository.save(book);
    }

    @Override
    public Optional<Book> findBookId(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found"));
        if (book.getAvailableCopies() < book.getTotalCopies()) {
            throw new BookHasActiveCopiesException("Cannot delete book with active borrowed copies");
        }
        bookRepository.deleteById(id);
    }

    @Override
    public List<Book> listBooks() {
        return bookRepository.findAll();
    }


    @Override
    public Book addAuthorToBook(Long bookId, Long authorId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
        Author author = authorRepository.findById(authorId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found"));
        book.getAuthors().add(author);
        return bookRepository.save(book);
    }

    @Override
    public Page<Book> searchBooks(
            String query,
            String isbn,
            String author,
            List<String> categories,
            Boolean available,
            int page,
            int pageSize,
            String sortBy) {

        Pageable pageable = PageRequest.of(page, pageSize, createSort(sortBy));
        Specification<Book> spec = BookSpecification.withFilters(query, isbn, author, categories, available);

        return bookRepository.findAll(spec, pageable);
    }

    @Override
    public List<String> getAllCategories() {
        return bookRepository.findAll().stream()
                .map(Book::getCategories)
                .filter(Objects::nonNull)
                .flatMap(Arrays::stream)
                .distinct()
                .toList();
    }

    @Override
    public Optional<Book> findById(Long id) {

        return bookRepository.findById(id);
    }
    private Sort createSort(String sortBy) {
        if (sortBy == null || sortBy.isEmpty()) return Sort.by("title").ascending();
        String[] parts = sortBy.split(":");
        String field = parts[0];
        boolean desc = parts.length > 1 && parts[1].equalsIgnoreCase("desc");
        return desc ? Sort.by(field).descending() : Sort.by(field).ascending();
    }

}
