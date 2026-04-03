package com.booksreview.brev.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetAllReviewByBookId_Reviews {
    private Long id;
    private String userId;
    private String review;
    private Integer ratingToTen;
    private LocalDateTime updatedOn;
}
