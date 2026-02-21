package com.capstone.librarymanagement.repository;
import com.capstone.librarymanagement.enumerator.LoanStatus;
import com.capstone.librarymanagement.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long>, JpaSpecificationExecutor<Loan> {

    List<Loan> findByUserId(Long userId);
    List<Loan> findByLoanStatus(LoanStatus status);
    List<Loan> findByBookId(Long bookId);
    List<Loan> findByLoanStatusAndUserId(LoanStatus status, Long userId);
    List<Loan> findByLoanStatusAndBookId(LoanStatus status, Long bookId);
    List<Loan> findByUserIdAndBookId(Long userId, Long bookId);
}

