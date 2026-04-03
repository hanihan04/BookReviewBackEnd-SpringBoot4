package com.booksreview.brev.dto;

import com.booksreview.brev.models.Book;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class ReviewDto {
    private Long id;
    @Valid
    private Book book;
    @Size(min = 4, message = "UserId is mandatory, minimal 4 chars.")
    private String userId;
    @Size(min = 10, message = "Review is mandatory, minimal 10 chars.")
    private String review;
    @NotNull(message = "ratingToTen is mandatory with value 1-10.")
    @Min(1)
    @Max(10)
    private Integer ratingToTen;
    private LocalDateTime addedOn;
    private LocalDateTime updatedOn;
}
