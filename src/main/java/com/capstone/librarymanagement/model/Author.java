package com.capstone.librarymanagement.model;

import com.capstone.librarymanagement.enumerator.Status;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "author")
@EntityListeners(AuditingEntityListener.class)
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;
    @Column(unique = true)
    private Long authorId;
    @Column(nullable = false)
    private String givenName;
    @Column
    private String familyName;
    private String fullName;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date birthDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date deathDate;

    private String biography;
    @Column
    @Enumerated(EnumType.STRING)
    private Status status;
    @ManyToMany(mappedBy = "authors")
    @JsonBackReference
    private Set<Book> books=new HashSet<>();
    @CreatedDate
    private Instant createdAt;
    @LastModifiedDate
    private Instant updateAt;
    @JsonProperty("numberOfBooks")
    public int getNumberOfBooks() {
        return books != null ? books.size() : 0;
    }

}
