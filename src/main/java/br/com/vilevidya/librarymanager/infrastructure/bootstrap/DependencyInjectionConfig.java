package br.com.vilevidya.librarymanager.infrastructure.bootstrap;

import br.com.vilevidya.librarymanager.application.ports.in.BookUseCase;
import br.com.vilevidya.librarymanager.application.ports.out.BookRepositoryPort;
import br.com.vilevidya.librarymanager.application.services.BookService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DependencyInjectionConfig {

    @Bean
    public BookUseCase bookUseCase(BookRepositoryPort bookRepositoryPort){
        return new BookService(bookRepositoryPort);
    }
}
