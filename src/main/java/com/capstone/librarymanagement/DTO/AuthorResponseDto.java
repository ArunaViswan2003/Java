package com.capstone.librarymanagement.DTO;

import com.capstone.librarymanagement.enumerator.Status;
import lombok.Data;

import java.util.Date;
@Data
public class AuthorResponseDto {
    private Long Id;
    private Date deathDate;
    private String biography;
    private Status status;


}
