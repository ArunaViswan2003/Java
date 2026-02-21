package com.capstone.librarymanagement.DTO;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthorRequestDto {
    @Column(unique = true)
    private Long authorId;
    @Column(nullable = false)
    private String givenName;
    @Column
    private String familyName;
    private String status;
    private String fullName;
    private Date birthDate;
    private Date deathDate;
    private String biography;
}
