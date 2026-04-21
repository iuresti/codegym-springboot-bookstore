package codegym.springboot.demo2.controller;

import codegym.springboot.demo2.dto.BookOrderDto;
import codegym.springboot.demo2.service.BookOrderService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RequestMapping("/api/orders")
@RestController
@AllArgsConstructor
public class BookOrderController {

    private final BookOrderService bookOrderService;

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public List<BookOrderDto> findAll() {

        log.info("Find all book orders");

        return bookOrderService.findAll();
    }
}
