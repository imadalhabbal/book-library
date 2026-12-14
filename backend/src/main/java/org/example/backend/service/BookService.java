package org.example.backend.service;



import lombok.RequiredArgsConstructor;
import org.example.backend.dto.BookRequest;
import org.example.backend.dto.BookResponse;
import org.example.backend.entity.Book;
import org.example.backend.repository.AuthorRepository;
import org.example.backend.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Transactional(readOnly = true)
    public List<BookResponse> findAll(){
        return bookRepository.findAll().stream()
                .filter(Book::getActive)
                .map(BookResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public BookResponse findById(Long id){
        return BookResponse.from(getActiveBook(id));
    }

    private Book getActiveBook(Long id){
        return bookRepository.findById(id)
                .filter(Book::getActive)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found" + id));
    }


    @Transactional
    public BookResponse create(BookRequest request){
        Book book = new Book();
        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        book.setDescription(request.description());
        book.setPublishedYear(request.publishedYear());
        book.setCategory(request.category());
        book.setCoverUrl(request.coverUrl());
        book.setTotalCopies(request.totalCopies());
        book.setAvailableCopies(request.totalCopies() );

        if(request.authorIds() != null){
            book.setAuthors(new HashSet<>(authorRepository.findAllById(request.authorIds())));
        }
        return BookResponse.from(bookRepository.save(book));
    }

    @Transactional
    public void delete(Long id){
       Book book = getActiveBook(id);
       book.setActive(false);

    }
    @Transactional
    public BookResponse update(Long id, BookRequest request){
        Book book = getActiveBook(id);
        // how many book is borrow
        int borrowed = book.getTotalCopies() - book.getAvailableCopies();
        if (request.totalCopies() < borrowed) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Cannot reduce copies below borrowed count: " + borrowed);
        }
        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        book.setDescription(request.description());
        book.setPublishedYear(request.publishedYear());
        book.setCategory(request.category());
        book.setCoverUrl(request.coverUrl());
        book.setTotalCopies(request.totalCopies());                   // users send
        book.setAvailableCopies(request.totalCopies() - borrowed);

        if (request.authorIds() != null) {
            book.setAuthors(new HashSet<>(authorRepository.findAllById(request.authorIds())));
        }
        return BookResponse.from(book);
    }
}


