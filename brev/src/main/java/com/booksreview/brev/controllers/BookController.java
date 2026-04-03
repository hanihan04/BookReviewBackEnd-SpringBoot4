package com.booksreview.brev.controllers;

import com.booksreview.brev.dto.BookDto;
import com.booksreview.brev.dto.BookListDto;
import com.booksreview.brev.services.BookService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/books")
public class BookController {
    private BookService bookService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<List<BookListDto>> getAllBooks(){
        List<BookListDto> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }

    @GetMapping("{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<BookDto> getBookById(@PathVariable("id") Long bookId){
        BookDto bookDto = bookService.getBookById(bookId);
        return ResponseEntity.ok(bookDto);
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<BookDto> addNewBook(@Valid @RequestBody BookDto bookDto){
        BookDto addedBook = bookService.addBook(bookDto);
        return new ResponseEntity<>(addedBook, HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<BookDto> updateBook(
            @PathVariable("id") Long bookId,
            @RequestBody BookDto updatedBook
    ){
        BookDto bookDto = bookService.updateBook(bookId, updatedBook);
        return ResponseEntity.ok(bookDto);
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<String> deleteBookById(@PathVariable("id") Long bookId){
        bookService.deleteBookById(bookId);
        return ResponseEntity.ok("Book with id "+ bookId+ " is deleted successfully! ");
    }

    @DeleteMapping("delete-by-title-writer")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<String> deleteBookByTitleAndWriter(@RequestBody BookDto req){
        if(req.getTitle() != null && req.getWriter() != null){
            bookService.deleteBookByReq(req.getTitle(), req.getWriter());
            return ResponseEntity.ok("Book with title "+req.getTitle()+ " by "+req.getWriter()+" is delete successfully! ");
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed Delete Book with title "+req.getTitle()+" by "+req.getWriter()+". ");
        }
    }


}
