package org.example.backend.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.backend.dto.AuthorRequest;
import org.example.backend.dto.AuthorResponse;
import org.example.backend.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping
    public List<AuthorResponse> findAll(){
        return  authorService.findAll();
    }
    @GetMapping("/{id}")
    public AuthorResponse findById(@PathVariable Long id){
        return  authorService.findById(id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AuthorResponse create(@Valid @RequestBody AuthorRequest request){
        return authorService.create(request);
    }

    @PutMapping("/{id}")
    public AuthorResponse update (@PathVariable Long id,
                                  @Valid @RequestBody AuthorRequest request){
        return  authorService.update(id, request);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        authorService.delete(id);
    }
}
