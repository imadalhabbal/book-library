package org.example.backend.dto;

import org.example.backend.entity.Author;

public record AuthorResponse(
        Long id,
        String name,
        String bio
) {

    public static AuthorResponse from (Author author){
        return new AuthorResponse(
                author.getId(),
                author.getName(),
                author.getBio()
        );
    }
}
