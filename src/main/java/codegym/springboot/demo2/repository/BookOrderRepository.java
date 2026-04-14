package codegym.springboot.demo2.repository;

import codegym.springboot.demo2.model.BookOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookOrderRepository extends JpaRepository<BookOrder, String> {
}
