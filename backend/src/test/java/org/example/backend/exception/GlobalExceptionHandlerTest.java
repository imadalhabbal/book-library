package org.example.backend.exception;

import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleStatus_returnsStatusAndReason() {
        // Arrange
        ResponseStatusException ex =
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found: 1");

        // Act
        ResponseEntity<ErrorResponse> response = handler.handleStatus(ex);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(404, response.getBody().status());
        assertEquals("Book not found: 1", response.getBody().message());
    }

    @Test
    void handleValidation_returnsBadRequestWithFieldMessage() {
        // Arrange: simulate "title must not be blank"
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(new Object(), "bookRequest");
        bindingResult.addError(new FieldError("bookRequest", "title", "must not be blank"));
        MethodArgumentNotValidException ex =
                new MethodArgumentNotValidException(null, bindingResult);

        // Act
        ResponseEntity<ErrorResponse> response = handler.handleValidation(ex);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().status());
        assertEquals("title: must not be blank", response.getBody().message());
    }

    @Test
    void handleConflict_returnsConflict() {
        // Arrange
        DataIntegrityViolationException ex = new DataIntegrityViolationException("duplicate");

        // Act
        ResponseEntity<ErrorResponse> response = handler.handleConflict(ex);

        // Assert
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals(409, response.getBody().status());
        assertEquals("Data conflict: ISBN already exists", response.getBody().message());
    }
}