package com.capstone.librarymanagement.DTO;
import com.capstone.librarymanagement.enumerator.LoanStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoanRequestDto {
    private Long bookId;
    private Long userId;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate startDate;
    @Enumerated(EnumType.STRING)
    private LoanStatus loanStatus;
    private int renewalUsed;
    private String notes;
}
