package com.capstone.librarymanagement.controller;
import com.capstone.librarymanagement.DTO.LoanRenewRequestDto;
import com.capstone.librarymanagement.DTO.LoanRenewResponseDto;
import com.capstone.librarymanagement.DTO.LoanRequestDto;
import com.capstone.librarymanagement.DTO.LoanResponseDto;
import com.capstone.librarymanagement.enumerator.LoanStatus;
import com.capstone.librarymanagement.model.Loan;
import com.capstone.librarymanagement.service.LoanService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/loans")
public class LoanController {
    @Autowired
    private LoanService loanService;
    @PostMapping
    public ResponseEntity<?> lendBook(@RequestBody LoanRequestDto request) {
        try {

            Loan loan = loanService.lendBook(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(loan);
        } catch (IllegalStateException e) {
            return ResponseEntity.unprocessableEntity().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }
    @PostMapping("/{loanId}/return")
    public ResponseEntity<LoanResponseDto> returnBook(
            @PathVariable Long loanId,
            @RequestBody LoanResponseDto request) {
        LoanResponseDto response = loanService.returnBook(loanId, request.getReturnDate());

        return ResponseEntity.ok(response);
    }
    @GetMapping
    public List<Loan> getLoans(
            @RequestParam(required = false) LoanStatus status,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long bookId
    ) {
        return loanService.getAllLoans(status, userId, bookId);
    }

    @GetMapping("/user/{userId}")
    public List<Loan> getLoansByUser(@PathVariable Long userId) {
        return loanService.getLoansByUser(userId);
    }

    @GetMapping("/{loanId}")
    public Loan getLoanById(@PathVariable Long loanId) {
        return loanService.getLoanById(loanId);
    }
    @PostMapping("/{loanId}/renew")
    public ResponseEntity<?> renewLoan(
            @PathVariable Long loanId,
            @RequestBody LoanRenewRequestDto request
    ) {
        try {
            LoanRenewResponseDto response = loanService.renewLoan(loanId, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException ex) {
            return ResponseEntity.unprocessableEntity().body(ex.getMessage());
        }
    }

    @PatchMapping("/{loanId}")
    public ResponseEntity<Loan> adjustLoanDetails(
            @PathVariable Long loanId,
            @RequestHeader(value = "If-Match", required = false) String ifMatch,
            @RequestBody LoanRequestDto body) {

        Long expectedVersion = null;
        if (ifMatch != null) {

            String unquoted = ifMatch.replace("\"", "");
            if (unquoted.startsWith("v")) {
                unquoted = unquoted.substring(1);
            }
            expectedVersion = Long.valueOf(unquoted);
        }

        try {
            Loan updated = loanService.updateLoan(
                    loanId,
                    body.getDueDate(),
                    body.getNotes(),
                    expectedVersion);

            String newEtag = "\"v" + updated.getVersion() + "\"";
            return ResponseEntity.ok()
                    .eTag(newEtag)
                    .body(updated);
        } catch (OptimisticLockingFailureException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

}



