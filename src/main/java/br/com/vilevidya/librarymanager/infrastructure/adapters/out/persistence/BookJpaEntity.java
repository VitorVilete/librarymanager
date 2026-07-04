package br.com.vilevidya.librarymanager.infrastructure.adapters.out.persistence;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name= "Books")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
}
