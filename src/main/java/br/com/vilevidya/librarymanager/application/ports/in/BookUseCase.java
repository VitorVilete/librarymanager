package br.com.vilevidya.librarymanager.application.ports.in;

import br.com.vilevidya.librarymanager.domain.Book;

import java.util.List;

public interface BookUseCase {
    Book createBook(String name, String description);
    Book findBookById(Long id);
    List<Book> getAllBooks();
}
