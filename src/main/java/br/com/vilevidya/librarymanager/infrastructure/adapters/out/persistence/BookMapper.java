package br.com.vilevidya.librarymanager.infrastructure.adapters.out.persistence;

import br.com.vilevidya.librarymanager.domain.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public BookJpaEntity toJpaEntity(Book book){
        return new BookJpaEntity(
                book.getId(),
                book.getName(),
                book.getDescription()
        );
    }

    public Book toDomain(BookJpaEntity jpaEntity){
        return new Book(
                jpaEntity.getId(),
                jpaEntity.getName(),
                jpaEntity.getDescription()
        );
    }
}
