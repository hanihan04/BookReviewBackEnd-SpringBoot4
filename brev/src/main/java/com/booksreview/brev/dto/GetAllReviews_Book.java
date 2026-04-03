package com.booksreview.brev.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetAllReviews_Book {
    private Long id;
    private String title;
    private String writer;
    private String synopsis;
    private String coverBook;
    private List<GetAllReviewByBookId_Reviews> reviews;
}
