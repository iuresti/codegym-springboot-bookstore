package codegym.springboot.demo2.controller;


import codegym.springboot.demo2.dto.BookDto;
import codegym.springboot.demo2.service.BookService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/books")
@RestController
@Slf4j
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<BookDto> save(@RequestBody BookDto book) {
        log.info("Save request for book {}", book);

        return new ResponseEntity<>(bookService.save(book), HttpStatus.ACCEPTED);
    }

    @GetMapping
    public List<BookDto> findAll() {
        log.info("Find all books");

        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public BookDto findById(@PathVariable("id") String bookId, HttpSession httpSession) {
        return bookService.getById(bookId);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteById(@PathVariable("id") String bookId) {

        bookService.delete(bookId);

        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<BookDto> updateBook(@PathVariable("id") String bookId, @RequestBody BookDto book) {

        book.setId(bookId);

        return new ResponseEntity<>(bookService.update(book), HttpStatus.OK);
    }
}
