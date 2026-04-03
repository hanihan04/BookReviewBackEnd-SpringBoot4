package com.booksreview.brev.mapper;

import com.booksreview.brev.dto.*;
import com.booksreview.brev.models.Review;

public class ReviewMapper {
    private static String truncateReview(String s, int l) {
        if(s == null || s.length() <= l) {
            return s;
        }
        return s.substring(0, l) + "...read more";
    }

    public static ReviewDto mapToReviewDto(Review review){
        ReviewDto reviewDto = ReviewDto.builder()
                .id(review.getId())
                .book(review.getBook())
                .userId(review.getUserId() != null ? review.getUserId() : "system")
                .review(review.getReview())
                .ratingToTen(review.getRatingToTen())
                .addedOn(review.getAddedOn())
                .updatedOn(review.getUpdatedOn())
                .build();
        return reviewDto;
    }

    public static Review mapToReview(ReviewDto review){
        Review reviewDto = Review.builder()
                .id(review.getId())
                .book(review.getBook())
                .userId(review.getUserId())
                .review(review.getReview())
                .ratingToTen(review.getRatingToTen())
                .addedOn(review.getAddedOn())
                .updatedOn(review.getUpdatedOn())
                .build();
        return reviewDto;
    }

    public static ReviewsListDto mapToReviewGetAllReviews(Review reviews){
        ReviewsListDto reviewsListDtoDto = ReviewsListDto.builder()
                .id(reviews.getId())
                .bookTitle(reviews.getBook().getTitle())
                .bookWriter(reviews.getBook().getWriter())
                .userId(reviews.getUserId())
                .review(truncateReview(reviews.getReview(), 37))
                .ratingToTen(reviews.getRatingToTen())
                .updatedOn(reviews.getUpdatedOn())
                .build();
        return reviewsListDtoDto;
    }

    public static GetAllReviewByBookId_Reviews mapToGetAllReviewByBookId_ReviewsDto(Review review){
        GetAllReviewByBookId_Reviews reviewsDto = GetAllReviewByBookId_Reviews.builder()
                .id(review.getId())
                .userId(review.getUserId())
                .review(truncateReview(review.getReview(),37))
                .ratingToTen(review.getRatingToTen())
                .updatedOn(review.getUpdatedOn())
                .build();
        return reviewsDto;
    }
}
