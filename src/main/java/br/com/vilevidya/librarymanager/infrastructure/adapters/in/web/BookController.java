package br.com.vilevidya.librarymanager.infrastructure.adapters.in.web;

import br.com.vilevidya.librarymanager.application.ports.in.BookUseCase;
import br.com.vilevidya.librarymanager.domain.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookUseCase bookUseCase;

    public BookController(BookUseCase bookUseCase) {
        this.bookUseCase = bookUseCase;
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestParam String name, @RequestParam String description){
        return ResponseEntity.ok(bookUseCase.createBook(name, description));
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAll(){
        return ResponseEntity.ok(bookUseCase.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id){
        return ResponseEntity.ok(bookUseCase.findBookById(id));
    }
}
