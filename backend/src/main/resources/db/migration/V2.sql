-- V2 seed data: sample books

INSERT INTO books (title, isbn, category, published_year, total_copies, available_copies, cover_url) VALUES
                                                                                                         ('Clean Code', '9780132350884', 'Programming', 2008, 3, 3, 'https://covers.openlibrary.org/b/isbn/9780132350884-M.jpg'),
                                                                                                         ('The Clean Coder', '9780137081073', 'Programming', 2011, 2, 2, 'https://covers.openlibrary.org/b/isbn/9780137081073-M.jpg'),
                                                                                                         ('Effective Java', '9780134685991', 'Programming', 2018, 3, 3, 'https://covers.openlibrary.org/b/isbn/9780134685991-M.jpg'),
                                                                                                         ('Head First Java', '9780596009205', 'Programming', 2005, 2, 2, 'https://covers.openlibrary.org/b/isbn/9780596009205-M.jpg'),
                                                                                                         ('Java Concurrency in Practice', '9780321349606', 'Programming', 2006, 2, 2, 'https://covers.openlibrary.org/b/isbn/9780321349606-M.jpg'),
                                                                                                         ('The Pragmatic Programmer', '9780135957059', 'Programming', 2019, 2, 2, 'https://covers.openlibrary.org/b/isbn/9780135957059-M.jpg'),
                                                                                                         ('Design Patterns', '9780201633610', 'Software Design', 1994, 2, 2, 'https://covers.openlibrary.org/b/isbn/9780201633610-M.jpg'),
                                                                                                         ('Refactoring', '9780134757599', 'Software Design', 2018, 4, 4, 'https://covers.openlibrary.org/b/isbn/9780134757599-M.jpg'),
                                                                                                         ('Domain-Driven Design', '9780321125217', 'Software Design', 2003, 1, 1, 'https://covers.openlibrary.org/b/isbn/9780321125217-M.jpg'),
                                                                                                         ('Code Complete', '9780735619678', 'Software Engineering', 2004, 2, 2, 'https://covers.openlibrary.org/b/isbn/9780735619678-M.jpg')
    ON CONFLICT (isbn) DO NOTHING;