package com.capstone.librarymanagement.DTO;

import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoanResponseDto {
        private Long loanId;
        private String status;
        private LocalDate returnDate;


}
