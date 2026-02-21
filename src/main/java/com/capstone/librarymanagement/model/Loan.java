package com.capstone.librarymanagement.model;

import com.capstone.librarymanagement.enumerator.LoanStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name="loans")
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime startDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;
    @Enumerated(EnumType.STRING)
    private LoanStatus loanStatus;
    private int renewalUsed;
    private String notes;
    @Column(name = "version")
    private Long version = 1L;

    @ManyToOne
    private User user;
    @ManyToOne
    private Book book;
    @CreatedDate
    private Instant createdAt;
    @LastModifiedDate
    private Instant updateAt;
}