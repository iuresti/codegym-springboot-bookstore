package codegym.springboot.demo2.repository;

import codegym.springboot.demo2.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, String> {
}
