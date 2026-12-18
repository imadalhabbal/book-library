package org.example.backend.controller;

import org.example.backend.dto.AuthorRequest;
import org.example.backend.dto.AuthorResponse;
import org.example.backend.service.AuthorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthorControllerTest {

    @Mock
    private AuthorService authorService;

    @InjectMocks
    private AuthorController authorController;

    private final AuthorResponse martin = new AuthorResponse(1L, "Martin", "bio");
    private final AuthorRequest request = new AuthorRequest("Martin", "bio");

    @Test
    void findAll_delegatesToService() {
        when(authorService.findAll()).thenReturn(List.of(martin));
        assertEquals(List.of(martin), authorController.findAll());
    }

    @Test
    void findById_delegatesToService() {
        when(authorService.findById(1L)).thenReturn(martin);
        assertEquals(martin, authorController.findById(1L));
    }

    @Test
    void create_delegatesToService() {
        when(authorService.create(request)).thenReturn(martin);
        assertEquals(martin, authorController.create(request));
    }

    @Test
    void update_delegatesToService() {
        when(authorService.update(1L, request)).thenReturn(martin);
        assertEquals(martin, authorController.update(1L, request));
    }

    @Test
    void delete_delegatesToService() {
        authorController.delete(1L);
        verify(authorService).delete(1L);
    }
}