package com.booksreview.brev.dto;

import com.booksreview.brev.models.Book;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetAllReviewByBookId_Book<T> {
    private Book book;
    private List<GetAllReviewByBookId_Reviews> reviews;
}
