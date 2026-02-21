package com.capstone.librarymanagement.DTO;

import lombok.Data;

@Data
public class BookResponseDto {
    private Long id;
    private String title;
    private String author;
    private String language;
    private String summary;
    private String coverImageUrl;


}
