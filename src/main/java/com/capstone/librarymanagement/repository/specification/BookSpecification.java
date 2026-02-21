package com.capstone.librarymanagement.repository.specification;

import com.capstone.librarymanagement.model.Author;
import com.capstone.librarymanagement.model.Book;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class BookSpecification {

    public static Specification<Book> withFilters(
            String query,
            String isbn,
            String author,
            List<String> categories,
            Boolean available
    ) {

        return (root, cq, cb) -> {

            List<Predicate> predicates = new ArrayList<>();


            if (query != null && !query.trim().isEmpty()) {

                String text = "%" + query.toLowerCase().trim() + "%";

                Predicate title = cb.like(cb.lower(root.get("title")), text);

                Join<Book, Author> authorJoin = root.join("authors", JoinType.LEFT);
                Predicate authorName = cb.like(cb.lower(authorJoin.get("fullName")), text);

                predicates.add(cb.or(title, authorName));
            }

            if (isbn != null && !isbn.trim().isEmpty()) {
                predicates.add(cb.equal(root.get("isbn"), isbn.trim()));
            }

            if (author != null && !author.trim().isEmpty()) {
                String text = "%" + author.toLowerCase().trim() + "%";
                Join<Book, Author> authorJoin = root.join("authors", JoinType.LEFT);
                predicates.add(cb.like(cb.lower(authorJoin.get("fullName")), text));
            }

            if (categories != null && !categories.isEmpty()) {

                Join<Book, String> categoryJoin = root.join("categories", JoinType.LEFT);

                List<Predicate> cats = new ArrayList<>();
                for (String c : categories) {
                    if (c != null && !c.isBlank()) {
                        cats.add(cb.equal(cb.lower(categoryJoin), c.toLowerCase().trim()));
                    }
                }

                if (!cats.isEmpty()) {
                    predicates.add(cb.or(cats.toArray(new Predicate[0])));
                }
            }

            if (available != null) {
                if (available) {
                    predicates.add(cb.gt(root.get("availableCopies"), 0));
                } else {
                    predicates.add(cb.le(root.get("availableCopies"), 0));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
