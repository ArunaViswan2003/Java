package com.capstone.librarymanagement.service;

import com.capstone.librarymanagement.DTO.LoanRenewRequestDto;
import com.capstone.librarymanagement.DTO.LoanRenewResponseDto;
import com.capstone.librarymanagement.DTO.LoanRequestDto;
import com.capstone.librarymanagement.DTO.LoanResponseDto;
import com.capstone.librarymanagement.enumerator.LoanStatus;
import com.capstone.librarymanagement.model.Loan;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface LoanService {
    public Loan lendBook(LoanRequestDto loanRequestDto);
    public LoanResponseDto returnBook(Long loanId, LocalDate returnDate);
    public List<Loan> getAllLoans(LoanStatus status, Long userId, Long bookId);
    public Loan getLoanById(Long loanId);
    public List<Loan> getLoansByUser(Long userId);
    public LoanRenewResponseDto renewLoan(Long loanId, LoanRenewRequestDto request);
    public Loan updateLoan(Long loanId, LocalDate newDueDate, String newNotes, Long expectedVersion);


}
