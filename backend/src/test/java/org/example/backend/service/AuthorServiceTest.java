package org.example.backend.service;

import org.example.backend.dto.AuthorRequest;
import org.example.backend.dto.AuthorResponse;
import org.example.backend.entity.Author;
import org.example.backend.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author author(Long id, String name) {
        Author a = new Author();
        a.setId(id);
        a.setName(name);
        a.setBio("bio");
        return a;
    }

    @Test
    void findAll_returnsAllAuthors() {
        when(authorRepository.findAll()).thenReturn(List.of(author(1L, "Martin"), author(2L, "Fowler")));

        List<AuthorResponse> result = authorService.findAll();

        assertEquals(2, result.size());
        assertEquals("Martin", result.get(0).name());
    }

    @Test
    void findById_returnsAuthor() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author(1L, "Martin")));

        AuthorResponse result = authorService.findById(1L);

        assertEquals("Martin", result.name());
    }

    @Test
    void findById_throwsWhenNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> authorService.findById(99L));
    }

    @Test
    void create_savesAuthor() {
        when(authorRepository.save(any(Author.class))).thenReturn(author(1L, "Martin"));

        AuthorResponse result = authorService.create(new AuthorRequest("Martin", "bio"));

        assertEquals(1L, result.id());
        verify(authorRepository).save(any(Author.class));
    }

    @Test
    void update_changesNameAndBio() {
        Author existing = author(1L, "Old");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(existing));

        AuthorResponse result = authorService.update(1L, new AuthorRequest("New", "new bio"));

        assertEquals("New", result.name());
        assertEquals("new bio", result.bio());
    }

    @Test
    void delete_removesAuthor() {
        Author existing = author(1L, "Martin");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(existing));

        authorService.delete(1L);

        verify(authorRepository).delete(existing);
    }
}