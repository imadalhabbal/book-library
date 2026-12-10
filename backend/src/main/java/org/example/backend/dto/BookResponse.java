package org.example.backend.dto;
import org.example.backend.entity.Author;
import org.example.backend.entity.Book;
import java.util.List;

public record BookResponse(
        Long id,
        String title,
        String isbn,
        String description,
        Integer publishedYear,
        String category,
        String coverUrl,
        Integer totalCopies,
        Integer availableCopies,
        List<String> authors
        ) {

    public static BookResponse from(Book book){
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getDescription(),
                book.getPublishedYear(),
                book.getCategory(),
                book.getCoverUrl(),
                book.getTotalCopies(),
                book.getAvailableCopies(),
                book.getAuthors().stream()
                        .map(Author::getName)
                        .toList()
        );
    }
}
