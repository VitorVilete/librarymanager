package br.com.vilevidya.librarymanager.infrastructure.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "br.com.vilevidya.librarymanager")
@EnableJpaRepositories(basePackages = "br.com.vilevidya.librarymanager.infrastructure.adapters.out.persistence")
@EntityScan(basePackages = "br.com.vilevidya.librarymanager.infrastructure.adapters.out.persistence")
public class LibrarymanagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibrarymanagerApplication.class, args);
	}

}
