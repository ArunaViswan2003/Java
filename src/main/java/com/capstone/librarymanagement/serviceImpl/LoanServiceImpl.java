package com.capstone.librarymanagement.serviceImpl;
import com.capstone.librarymanagement.DTO.LoanRenewRequestDto;
import com.capstone.librarymanagement.DTO.LoanRenewResponseDto;
import com.capstone.librarymanagement.DTO.LoanRequestDto;
import com.capstone.librarymanagement.DTO.LoanResponseDto;
import com.capstone.librarymanagement.enumerator.LoanStatus;
import com.capstone.librarymanagement.enumerator.Status;
import com.capstone.librarymanagement.model.Book;
import com.capstone.librarymanagement.model.Loan;
import com.capstone.librarymanagement.model.User;
import com.capstone.librarymanagement.repository.BookRepository;
import com.capstone.librarymanagement.repository.LoanRepository;
import com.capstone.librarymanagement.repository.UserRepository;
import com.capstone.librarymanagement.service.LoanService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LoanServiceImpl implements LoanService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private LoanRepository loanRepository;
    @Override
    public Loan lendBook(LoanRequestDto request) {
        Long bookId = request.getBookId();
        Long userId = request.getUserId();
        LocalDateTime startDate = request.getLoanDate().atStartOfDay();
        LocalDateTime dueDate = request.getDueDate().atStartOfDay();
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("No available copies of this book.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (user.getStatus() != Status.ACTIVE) {
            throw new IllegalStateException("User is not active.");
        }


        long activeLoans = loanRepository.count();
        if (activeLoans >= 5) {
            throw new IllegalStateException("User has reached loan limit.");
        }

        Loan loan = new Loan();
        loan.setBook(book);
        loan.setUser(user);
        loan.setStartDate(startDate);
        loan.setDueDate(dueDate);
        loan.setLoanStatus(LoanStatus.ACTIVE);
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        return loanRepository.save(loan);
    }
    @Override
    public List<Loan> getAllLoans(LoanStatus status, Long userId, Long bookId) {
        if (status != null && userId != null)
            return loanRepository.findByLoanStatusAndUserId(status, userId);
        if (status != null && bookId != null)
            return loanRepository.findByLoanStatusAndBookId(status, bookId);
        if (userId != null && bookId != null)
            return loanRepository.findByUserIdAndBookId(userId, bookId);
        if (status != null)
            return loanRepository.findByLoanStatus(status);
        if (userId != null)
            return loanRepository.findByUserId(userId);
        if (bookId != null)
            return loanRepository.findByBookId(bookId);
        return loanRepository.findAll();
    }
    @Override
    public List<Loan> getLoansByUser(Long userId) {
        return loanRepository.findByUserId(userId);
    }
    @Override
    public Loan getLoanById(Long loanId) {
        return loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
    }
    @Override
    public LoanResponseDto returnBook(Long loanId, LocalDate returnDate) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.setReturnDate(returnDate.atStartOfDay());
        loan.setLoanStatus(LoanStatus.RETURNED);

        Book book = loan.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);

        bookRepository.save(book);
        loanRepository.save(loan);

        return new LoanResponseDto(
                loan.getId(),
                loan.getLoanStatus().name(),
                loan.getReturnDate().toLocalDate()
        );
    }
@Override
    public LoanRenewResponseDto renewLoan(Long loanId, LoanRenewRequestDto request) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        if (loan.getLoanStatus() != LoanStatus.ACTIVE) {
            throw new RuntimeException("Loan is not active. Renewal denied.");
        }

        if (loan.getRenewalUsed() >= 1) {
            throw new RuntimeException("Renewal limit reached. Only 1 renewal allowed.");
        }

        loan.setDueDate(request.getNewDueDate().atStartOfDay());
        loan.setRenewalUsed(loan.getRenewalUsed() + 1);

        loanRepository.save(loan);

        return new LoanRenewResponseDto(
                loan.getId(),
                loan.getDueDate().toLocalDate().toString(),
                loan.getRenewalUsed()
        );
    }
    @Override
    public Loan updateLoan(Long loanId, LocalDate newDueDate, String newNotes, Long expectedVersion) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new EntityNotFoundException("Loan not found: " + loanId));

        if (expectedVersion != null && !loan.getVersion().equals(expectedVersion)) {
            throw new OptimisticLockingFailureException("Version mismatch for Loan " + loanId);
        }

        if (newDueDate != null) {
            loan.setDueDate(newDueDate.atStartOfDay());
        }
        if (newNotes != null) {
            loan.setNotes(newNotes);
        }

        return loanRepository.save(loan);
    }
}


