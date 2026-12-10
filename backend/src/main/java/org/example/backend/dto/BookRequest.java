package org.example.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record BookRequest(

        @NotBlank @Size(max = 255) String title,
        @Size(max = 20) String isbn,
        String description,
        Integer publishedYear,
        @Size(max = 100) String category,
        @Size(max = 500) String coverUrl,
        @NotNull Integer totalCopies,
        List<Long> authorIds
) {



}

