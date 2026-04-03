package com.booksreview.brev.services.impl;

import com.booksreview.brev.config.CurrentUser;
import com.booksreview.brev.dto.BookDto;
import com.booksreview.brev.dto.BookListDto;
import com.booksreview.brev.exception.ResourceNotFoundException;
import com.booksreview.brev.mapper.BookMapper;
import com.booksreview.brev.models.Book;
import com.booksreview.brev.repositories.BookRepository;
import com.booksreview.brev.services.BookService;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class BookServiceImp implements BookService {
    private BookRepository bookRepository;
    private CurrentUser currentUser;

    @Override
    @Cacheable(key = "'getAllBooks'", value = "books:")
    public List<BookListDto> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        return books.stream().map((book) -> BookMapper.mapToBookListDto(book)).collect(Collectors.toList());
    }

    @Override
    @Cacheable(key = "'bookId:' + #bookId", value = "booksById:")
    public BookDto getBookById(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book is not Exist with id: "+bookId));
        return BookMapper.mapToBookDto(book);
    }

    @Override
    @CacheEvict(allEntries = true, value = "books:")
    public BookDto addBook(BookDto bookDto) {
        String username = currentUser.currentUsername();

        try{
            Book book = BookMapper.mapToBook(bookDto);
            book.setAddedBy(username);
            book.setUpdateBy(username);
            book.setCoverBook("https://ribabooks.com/images/thumbs/def/default-image_600.png");
            Book addedBook = bookRepository.save(book);
            return BookMapper.mapToBookDto(addedBook);
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed Add new book.");
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed Add new book.");
        }
    }

    @Override
    @CachePut(key = "'bookId:' + #bookId", value = "booksById:")
    public BookDto updateBook(Long bookId, BookDto updatedBook) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book is not found with id: "+bookId));
        try {
            Boolean x = false;
            if(currentUser.isRoleAdmin() == true){
                x = true;
            } else {
                if(currentUser.isEqualsToCurrentUsername(book.getAddedBy()) == true){
                    x = true;
                }
            }

            if(x == true){
                book.setTitle(updatedBook.getTitle());
                book.setWriter(updatedBook.getWriter());
                book.setCoverBook(updatedBook.getCoverBook());
                book.setNote(updatedBook.getNote());
                book.setSynopsis(updatedBook.getSynopsis());
                book.setPublishMonthYear(updatedBook.getPublishMonthYear());
                book.setUpdateBy(currentUser.currentUsername()); //Soon connect to userId

                Book updatedBookObj = bookRepository.save(book);

                return BookMapper.mapToBookDto(updatedBookObj);
            }else {
                throw new RuntimeException("This Book only can be updated by ADMIN or user "+book.getAddedBy());
            }
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed Update book with id: "+ bookId);
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed Update book with id: "+ bookId);
        }
    }

    @Override
    @CacheEvict(key = "'bookId:' + #bookId", value = "booksById:")
    public void deleteBookById(Long bookId) {
        bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book is not exists with given id: "+ bookId));

        try {
            bookRepository.deleteById(bookId);
            bookRepository.flush();
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed Delete book with id: "+ bookId);
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed Delete book with id: "+ bookId);
        }
    }

    @Override
    @CacheEvict(key = "'bookId:' + #bookId", value = "booksById:")
    public void deleteBookByReq(String title, String writer) {
        Book book = bookRepository.findByTitleAndWriter(title,writer)
                .orElseThrow(() -> new ResourceNotFoundException("Book is not exists with given with title '"+ title+"' by writer '"+writer+"'."));

        try {
//            bookRepository.deleteByTitleAndWriter(title, writer);
            Long bookId = book.getId();
            bookRepository.deleteById(bookId);
            bookRepository.flush();
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed Delete book with title '"+ title+"' by writer '"+writer+"'.");
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed Delete book with title '"+ title+"' by writer '"+writer+"'.");
        }
    }
}
