package com.capstone.librarymanagement.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanRenewResponseDto {
    private Long loanId;
    private String dueDate;
    private int renewCount;

}
