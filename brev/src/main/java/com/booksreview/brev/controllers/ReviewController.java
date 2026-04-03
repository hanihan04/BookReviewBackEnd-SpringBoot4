package com.booksreview.brev.controllers;

import com.booksreview.brev.dto.*;
import com.booksreview.brev.services.ReviewService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/books")
public class ReviewController {
    private ReviewService reviewService;

    @GetMapping("/reviews")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<List<ReviewsListDto>> getAllReviews() {
        return ResponseEntity.ok(reviewService.getAllReviewsBooks());
    }

    @GetMapping("/{bookId}/reviews")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<GetAllReviewByBookId_Book<GetAllReviewByBookId_Reviews>> getAllReviewsByIdBook(@PathVariable("bookId") Long bookId){
        return ResponseEntity.ok(reviewService.getAllReviewsByIdBook(bookId));
    }

    @GetMapping("/reviews/{reviewId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<ReviewDto> getReviewDetail(@PathVariable("reviewId") Long reviewId){
        return ResponseEntity.ok(reviewService.getReviewDetail(reviewId));
    }

    @PostMapping("/{bookId}/reviews")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<ReviewDto> addReviewOfBook(
            @PathVariable Long bookId,
            @Valid @RequestBody ReviewDto reviewDto
    ){
        ReviewDto addedReview = reviewService.addReview(bookId, reviewDto);
        return new ResponseEntity<>(addedReview, HttpStatus.CREATED);
    }

    @PutMapping("/reviews/{reviewId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<ReviewDto> updateReview(
            @PathVariable("reviewId") Long reviewId,
            @Valid @RequestBody ReviewEditDto reviewReq
    ){
        ReviewDto updateReview = reviewService.updateReview(reviewId, reviewReq);
        return ResponseEntity.ok(updateReview);
    }

    @DeleteMapping("/reviews/{reviewId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<String> deleteReviewById(@PathVariable Long reviewId){
        return ResponseEntity.ok(reviewService.deleteReviewById(reviewId));
    }

}
