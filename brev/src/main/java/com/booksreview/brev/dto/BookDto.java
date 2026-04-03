package com.booksreview.brev.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookDto {
    @Valid

    private Long id;
    @NotNull(message = "Title is mandatory, minimal 3 chars.")
    @Size(min = 3, message = "Title is mandatory, minimal 3 chars.")
    private String title;

    @NotNull(message = "Writer is mandatory, minimal 1 chars.")
    @Size(min = 1, message = "Writer is mandatory, minimal 1 chars.")
    private String writer;
    private LocalDate publishMonthYear;
    private String coverBook;
    private String note;
    private String synopsis;
    private LocalDateTime addedOn;
    private String addedBy;
    private LocalDateTime updateOn;
    private String updateBy;
}
