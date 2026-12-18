package org.example.backend.service;


import lombok.RequiredArgsConstructor;
import org.example.backend.dto.AuthorRequest;
import org.example.backend.dto.AuthorResponse;
import org.example.backend.entity.Author;
import org.example.backend.repository.AuthorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;

    @Transactional(readOnly = true)
    public List<AuthorResponse> findAll(){
        return authorRepository.findAll().stream()
                .map(AuthorResponse::from).toList();
    }



    @Transactional(readOnly = true)
    public AuthorResponse findById(Long id){
        return AuthorResponse.from(getAuthor(id));
    }
    @Transactional
    public AuthorResponse create(AuthorRequest request){
        Author author = new Author();
        author.setName(request.name());
        author.setBio(request.bio());
        return AuthorResponse.from(authorRepository.save(author));
    }
    @Transactional
    public AuthorResponse update(Long id, AuthorRequest request){
        Author author = getAuthor(id);
        author.setName(request.name());
        author.setBio(request.bio());
        return AuthorResponse.from(author);
    }
    @Transactional
    public void delete(Long id) {
        Author author = getAuthor(id);
        authorRepository.delete(author);
    }

    private Author getAuthor(Long id){
        return authorRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Author not found: " + id));
    }


}
