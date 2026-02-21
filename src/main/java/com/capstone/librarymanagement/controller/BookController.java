package com.capstone.librarymanagement.controller;
import com.capstone.librarymanagement.DTO.BookRequestDto;
import com.capstone.librarymanagement.DTO.BookResponseDto;
import com.capstone.librarymanagement.Exception.BookHasActiveCopiesException;
import com.capstone.librarymanagement.Exception.BookNotFoundException;
import com.capstone.librarymanagement.model.Book;
import com.capstone.librarymanagement.repository.AuthorRepository;
import com.capstone.librarymanagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    private BookService bookService;
    @Autowired
    private AuthorRepository authorRepository;
    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody BookRequestDto bookDto) {
        try {
            return ResponseEntity.status(201).body(bookService.createBook(bookDto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(409).body(e.getMessage());
        }
    }
    @PutMapping("/{bookId}/authors/{authorId}")
    public Book linkAuthorToBook(@PathVariable Long bookId, @PathVariable Long authorId) {
        return bookService.addAuthorToBook(bookId, authorId);
    }
@PatchMapping("/bookId/{bookId}")
public ResponseEntity<?> updateBook(
        @PathVariable Long bookId,
        @RequestBody BookResponseDto bookResponseDto) {
    try {
        var res = bookService.updateBook(bookId, bookResponseDto);
        return ResponseEntity.ok(res);
    } catch (RuntimeException e) {
        return ResponseEntity.status(409).body(e.getMessage());
    }
}


@DeleteMapping("/{id}")
public ResponseEntity<?> deleteBook(@PathVariable Long id) {
    try {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    } catch (BookHasActiveCopiesException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    } catch (BookNotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
}

    @GetMapping
    public ResponseEntity<Page<Book>> getBooks(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) String author,
            @RequestParam(value = "category", required = false) List<String> categories,
            @RequestParam(required = false) Boolean available,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String sortBy) {

        page = Math.max(page, 0);
        if (pageSize < 1 || pageSize > 100) pageSize = 10;

        Page<Book> response = bookService.searchBooks(
                query, isbn, author, categories, available, page, pageSize, sortBy);

        return ResponseEntity.ok(response);
    }
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getCategories() {
        List<String> categories = bookService.getAllCategories();
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Book>> getBookById(@PathVariable Long id) {
        Optional<Book> book = bookService.findById(id);
        if (!book.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(book);
    }



}

