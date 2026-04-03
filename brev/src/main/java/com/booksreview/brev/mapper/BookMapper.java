package com.booksreview.brev.mapper;

import com.booksreview.brev.dto.BookDto;
import com.booksreview.brev.dto.BookListDto;
import com.booksreview.brev.models.Book;

public class BookMapper {
    private static String truncateSynopsis(String s, int l) {
        if (s == null || s.length() <= l) {
            return s;
        }
        return s.substring(0, l) + "...read more";
    }

    public static BookDto mapToBookDto(Book book) {
        BookDto bookDto = BookDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .writer(book.getWriter() != null ? book.getWriter() : "unknown")
                .publishMonthYear(book.getPublishMonthYear())
                .coverBook(book.getCoverBook() != null ? book.getCoverBook() : "https://ribabooks.com/images/thumbs/def/default-image_600.png")
                .note(book.getNote() != null ? book.getNote() : "")
                .synopsis(book.getSynopsis() != null ? book.getSynopsis() : "-")
                .addedOn(book.getAddedOn())
                .addedBy(book.getAddedBy() != null ? book.getAddedBy() : "system")
                .updateOn(book.getUpdateOn())
                .updateBy(book.getUpdateBy() != null ? book.getUpdateBy() : "system")
                .build();
        return bookDto;
    }

    public static BookListDto mapToBookListDto(Book book) {
        BookListDto bookListDto = BookListDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .writer(book.getWriter())
                .synopsis(book.getSynopsis() != null ? truncateSynopsis(book.getSynopsis(), 37) : "-")
                .coverBook(book.getCoverBook() != null ? book.getCoverBook() : "https://ribabooks.com/images/thumbs/def/default-image_600.png")
                .build();
        return bookListDto;
    }

    public static Book mapToBook(BookDto book) {
        Book bookDto = Book.builder()
                .id(book.getId())
                .title(book.getTitle())
                .writer(book.getWriter())
                .publishMonthYear(book.getPublishMonthYear())
                .coverBook(book.getCoverBook())
                .note(book.getNote())
                .synopsis(book.getSynopsis())
                .addedOn(book.getAddedOn())
                .addedBy(book.getAddedBy())
                .updateOn(book.getUpdateOn())
                .updateBy(book.getUpdateBy())
                .build();
        return bookDto;
    }

}
