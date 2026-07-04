package br.com.vilevidya.librarymanager.infrastructure.adapters.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataBookRepository extends JpaRepository<BookJpaEntity, Long> {
}
