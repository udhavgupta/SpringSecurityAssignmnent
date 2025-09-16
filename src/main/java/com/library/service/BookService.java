package com.library.service;

import com.library.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();

    public BookService() {
        books.add(new Book(1L, "The Lord of the Rings", "J.R.R. Tolkien", "978-0618053267", true));
        books.add(new Book(2L, "Pride and Prejudice", "Jane Austen", "978-0141439518", true));
        books.add(new Book(3L, "To Kill a Mockingbird", "Harper Lee", "978-0446310789", false));
        books.add(new Book(4L, "1984", "George Orwell", "978-0451524935", true));
    }

    public List<Book> findAll() {
        return books;
    }

    public Optional<Book> findById(Long id) {
        return books.stream().filter(book -> book.getId().equals(id)).findFirst();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void deleteBook(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }

    public void updateBook(Long id, Book updatedBook) {
        findById(id).ifPresent(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setIsbn(updatedBook.getIsbn());
            book.setAvailable(updatedBook.isAvailable());
        });
    }
}