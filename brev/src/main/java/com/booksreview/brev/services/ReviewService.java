package com.booksreview.brev.services;

import com.booksreview.brev.dto.*;
import jakarta.validation.Valid;
import java.util.List;

public interface ReviewService {
    GetAllReviewByBookId_Book<GetAllReviewByBookId_Reviews> getAllReviewsByIdBook(Long bookId);

    List<ReviewsListDto> getAllReviewsBooks();

    ReviewDto getReviewDetail(Long reviewId);

    ReviewDto addReview(Long bookId, ReviewDto reviewDto);

    ReviewDto updateReview(Long reviewId, @Valid ReviewEditDto reviewReq);

    String deleteReviewById(Long reviewId);
}
