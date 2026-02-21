package com.capstone.librarymanagement.DTO;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
public class LoanRenewRequestDto {
    private LocalDate newDueDate;
}
