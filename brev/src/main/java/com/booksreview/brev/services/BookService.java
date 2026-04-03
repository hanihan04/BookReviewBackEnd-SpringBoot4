package com.booksreview.brev.services;

import com.booksreview.brev.dto.BookDto;
import com.booksreview.brev.dto.BookListDto;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public interface BookService {
    List<BookListDto> getAllBooks();

    BookDto getBookById(Long bookId);

    BookDto addBook(BookDto bookDto);

    BookDto updateBook(Long bookId, BookDto updatedBook);

    void deleteBookById(Long bookId);

    void deleteBookByReq(@NotEmpty(message = "title is mandatory") @NotNull(message = "title is mandatory") String title, @NotEmpty(message = "writer is mandatory") @NotNull(message = "writer is mandatory") String writer);

}
