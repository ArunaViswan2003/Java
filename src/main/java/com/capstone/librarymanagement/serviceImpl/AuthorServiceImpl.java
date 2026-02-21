package com.capstone.librarymanagement.serviceImpl;
import com.capstone.librarymanagement.DTO.AuthorRequestDto;
import com.capstone.librarymanagement.DTO.AuthorResponseDto;
import com.capstone.librarymanagement.Exception.AuthorHasLinkedBooksException;
import com.capstone.librarymanagement.Exception.AuthorNotFoundException;
import com.capstone.librarymanagement.enumerator.Status;
import com.capstone.librarymanagement.model.Author;
import com.capstone.librarymanagement.model.Book;
import com.capstone.librarymanagement.repository.AuthorRepository;
import com.capstone.librarymanagement.repository.BookRepository;
import com.capstone.librarymanagement.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class AuthorServiceImpl implements AuthorService {
    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private BookRepository bookRepository;
    @Override

    public Author createAuthor(AuthorRequestDto authorRequestDto) {
        Optional<Author> existingAuthor = authorRepository.findById(authorRequestDto.getAuthorId());
        if(existingAuthor.isPresent()) {
            throw new RuntimeException("Book with ISBN " + authorRequestDto.getAuthorId() + " already exists!");
        }
        Author author=new Author();
        author.setAuthorId(authorRequestDto.getAuthorId());
        author.setBirthDate(authorRequestDto.getBirthDate());
        author.setBiography(authorRequestDto.getBiography());
        author.setDeathDate(authorRequestDto.getDeathDate());
        author.setFullName(authorRequestDto.getFullName());
        author.setFamilyName(authorRequestDto.getFamilyName());
        author.setGivenName(authorRequestDto.getGivenName());
        author.setStatus(Status.valueOf(authorRequestDto.getStatus()));
        return authorRepository.save(author);
    }

    @Override
    public Author updateAuthor(Long authorId, AuthorResponseDto authorResponseDto) {
        Author author = authorRepository.findByAuthorId(authorId)
                .orElseThrow(() -> new AuthorNotFoundException("Author not found"));

        author.setBiography(authorResponseDto.getBiography());
        author.setDeathDate(authorResponseDto.getDeathDate());
        author.setStatus(authorResponseDto.getStatus());

        return authorRepository.save(author);
    }

    @Override
    public List<Author> listAuthor() {
        return authorRepository.findAll(Sort.by("fullName").ascending());
    }

@Override
public void deleteAuthor(Long id) {
    Author author = authorRepository.findById(id)
            .orElseThrow(() -> new AuthorNotFoundException("Author not found with ID: " + id));

    if (!author.getBooks().isEmpty()) {
        throw new AuthorHasLinkedBooksException("Cannot delete author with linked books");
    }

    author.setStatus(Status.SUSPENDED);
    authorRepository.save(author);
}

@Override
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }
@Override
    public Author getAuthorById(Long authorId) {
        return authorRepository.findByAuthorId(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found"));
    }
@Override
    public List<Book> getBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthors_Id(authorId);
    }
}
