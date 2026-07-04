package br.com.vilevidya.librarymanager.application.services;

import br.com.vilevidya.librarymanager.application.ports.in.BookUseCase;
import br.com.vilevidya.librarymanager.application.ports.out.BookRepositoryPort;
import br.com.vilevidya.librarymanager.domain.Book;
import br.com.vilevidya.librarymanager.domain.exception.BookNotFoundException;
import org.springframework.data.crossstore.ChangeSetPersister;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class BookService implements BookUseCase {

    private final BookRepositoryPort repositoryPort;
    private final AtomicLong idGenerator = new AtomicLong(1);

    public BookService(BookRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }


    @Override
    public Book createBook(String name, String description) {
        Book book = new Book(null, name, description);
        return repositoryPort.save(book);
    }

    @Override
    public Book findBookById(Long id) {
        return repositoryPort.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ID: " + id));
    }

    @Override
    public List<Book> getAllBooks() {
        return repositoryPort.findAll();
    }

}
