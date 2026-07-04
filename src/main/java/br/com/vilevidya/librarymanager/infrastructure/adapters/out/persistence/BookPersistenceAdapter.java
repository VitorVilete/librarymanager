package br.com.vilevidya.librarymanager.infrastructure.adapters.out.persistence;

import br.com.vilevidya.librarymanager.application.ports.out.BookRepositoryPort;
import br.com.vilevidya.librarymanager.domain.Book;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class BookPersistenceAdapter implements BookRepositoryPort {

    private final SpringDataBookRepository repository;
    private final BookMapper mapper;

    public BookPersistenceAdapter(SpringDataBookRepository repository, BookMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Book save(Book book) {
        // 1. Map pure domain object to JPA Entity
        BookJpaEntity jpaEntity = mapper.toJpaEntity(book);

        // 2. Save using Spring Data
        BookJpaEntity savedEntity = repository.save(jpaEntity);

        // 3. Map back to domain model so the application layer doesn't see database details
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Book> findById(Long id) {
        return repository.findById(id)         // 1. Fetch JPA Entity from DB (returns Optional<BookJpaEntity>)
                .map(mapper::toDomain);        // 2. If present, convert it to a pure Domain Product
    }

    @Override
    public List<Book> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
