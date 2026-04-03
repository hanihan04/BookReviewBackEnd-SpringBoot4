package com.booksreview.brev.dto;

import com.booksreview.brev.models.Book;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReviewEditDto {
    private Long id;
    @Valid

    private Book book;
    private String userId;
    @NotNull(message = "review is mandatory.")
    @NotEmpty(message = "review is mandatory.")
    private String review;
    @NotNull(message = "ratingToTen is mandatory with value 1-10.")
    @Min(1)
    @Max(10)
    private Integer ratingToTen;
    private LocalDateTime addedOn;
    private LocalDateTime updatedOn;
}
