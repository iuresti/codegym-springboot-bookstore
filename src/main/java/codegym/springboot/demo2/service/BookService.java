package codegym.springboot.demo2.service;

import codegym.springboot.demo2.dto.BookDto;
import codegym.springboot.demo2.model.Book;
import codegym.springboot.demo2.repository.BookRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
public class BookService {

    private static final int DEFAULT_RATING = 5;

    private final BookRepository bookRepository;

    @Transactional
    public BookDto save(BookDto bookDto) {

        Book bookEntity = new Book();

        BeanUtils.copyProperties(bookDto, bookEntity);

        if (bookEntity.getId() == null) {
            bookEntity.setId(UUID.randomUUID().toString());
        }

        bookRepository.save(bookEntity);

        bookDto.setId(bookEntity.getId());

        return bookDto;
    }

    @Transactional
    public BookDto update(BookDto bookDto) {

        Book bookEntity = bookRepository.findById(bookDto.getId()).orElseThrow();

        BeanUtils.copyProperties(bookDto, bookEntity);

        bookRepository.save(bookEntity);

        return bookDto;
    }

    public List<BookDto> findAll() {

        log.info("Find all books in service");

        return bookRepository.findAll().stream()
                .map(entity -> {
                    BookDto bookDto = new BookDto();

                    log.info("Building book block {}", entity.getTitle());

                    BeanUtils.copyProperties(entity, bookDto);

                    bookDto.setRating(DEFAULT_RATING);

                    return bookDto;
                })
                .collect(Collectors.toList());
    }

    @Transactional
    public void delete(String id) {
        bookRepository.deleteById(id);

        log.debug("Removed Book with id: {}", id);
    }

    public BookDto getById(String id){
        Book bookEntity = bookRepository.findById(id).orElseThrow();
        BookDto bookDto = new BookDto();

        BeanUtils.copyProperties(bookEntity, bookDto);

        return bookDto;
    }
}
