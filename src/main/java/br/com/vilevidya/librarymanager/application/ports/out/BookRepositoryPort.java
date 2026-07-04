package br.com.vilevidya.librarymanager.application.ports.out;

import br.com.vilevidya.librarymanager.domain.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepositoryPort {
    Book save(Book book);
    Optional<Book> findById(Long id);
    List<Book> findAll();
}
