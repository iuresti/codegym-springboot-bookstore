package codegym.springboot.demo2.repository;

import codegym.springboot.demo2.model.BooksByOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BooksByOrderRepository extends JpaRepository<BooksByOrder, String> {

    List<BooksByOrder> findByOrderId(String orderId);

}
