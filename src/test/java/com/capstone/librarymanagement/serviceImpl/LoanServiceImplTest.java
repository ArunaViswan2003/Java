package com.capstone.librarymanagement.serviceImpl;
import com.capstone.librarymanagement.DTO.LoanRenewRequestDto;
import com.capstone.librarymanagement.DTO.LoanRenewResponseDto;

import com.capstone.librarymanagement.enumerator.LoanStatus;
import com.capstone.librarymanagement.model.Loan;
import com.capstone.librarymanagement.repository.LoanRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.time.LocalDate;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

public class   LoanServiceImplTest {
    @InjectMocks
    LoanServiceImpl loanService;

    @Mock
    LoanRepository loanRepository;
    @Before
    public void setUp(){
        MockitoAnnotations.openMocks(this);
    }
    @Test
    public void renewLoanTest(){
        LoanRenewRequestDto loanRenewRequestDto=new LoanRenewRequestDto();
        loanRenewRequestDto.setNewDueDate(LocalDate.of(2025,10,12));
        Loan loan = new Loan();
        loan.setId(1L);
        loan.setLoanStatus(LoanStatus.ACTIVE);
        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        LoanRenewResponseDto response = loanService.renewLoan(1L,loanRenewRequestDto);
        assertNotNull(response);
        assertEquals(1L, response.getLoanId());
        assertEquals(LoanStatus.ACTIVE,loan.getLoanStatus());

    }

    @Test
    public  void renewLoanReturnedTest(){
        LoanRenewRequestDto loanRenewRequestDto=new LoanRenewRequestDto();
        loanRenewRequestDto.setNewDueDate(LocalDate.ofEpochDay(12/10/2025));
        Loan loan = new Loan();
        loan.setId(2L);
        loan.setLoanStatus(LoanStatus.RETURNED);
        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
            loanService.renewLoan(1L,loanRenewRequestDto);
        });

    }
    @Test
    public void renewLoanRenewalDate(){
        LoanRenewRequestDto loanRenewRequestDto=new LoanRenewRequestDto();
        loanRenewRequestDto.setNewDueDate(LocalDate.ofEpochDay(12/10/2025));

    Loan loan=new Loan();
    loan.setRenewalUsed(0);

        RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
            loanService.renewLoan(1L, loanRenewRequestDto);
        });

    }


    }


