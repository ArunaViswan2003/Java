package com.capstone.librarymanagement.DTO;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestDto {
    @Column(nullable = false)
    private String title;
    private String subtitle;
    @Column(unique = true)
    private String isbn;
    private String edition;
    private int publishedYear;
    private String language;
    @ElementCollection
    @CollectionTable(name = "book_categories", joinColumns = @JoinColumn(name = "id"))
    @Column(name = "categories")
    private  String[] categories=new String[6];
    private String summary;
    private String coverImageUrl;
    private int totalCopies;
    private int availableCopies;
}
