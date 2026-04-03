package com.booksreview.brev.services.impl;

import com.booksreview.brev.config.CurrentUser;
import com.booksreview.brev.dto.*;
import com.booksreview.brev.exception.ResourceNotFoundException;
import com.booksreview.brev.mapper.ReviewMapper;
import com.booksreview.brev.models.Review;
import com.booksreview.brev.repositories.BookRepository;
import com.booksreview.brev.repositories.ReviewRepository;
import com.booksreview.brev.services.ReviewService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Slf4j
public class ReviewServiceImpl implements ReviewService {
    private ReviewRepository reviewRepository;
    private BookRepository bookRepository;
    private CurrentUser currentUser;

    @Override
    @Cacheable(key = "'getAllReviews'", value = "reviews:")
    public List<ReviewsListDto> getAllReviewsBooks() {
        List<Review> reviews = reviewRepository.findAll();
        if(reviews.isEmpty()) {
            throw new ResourceNotFoundException("There is no any reviews.");
        } else {
            List<ReviewsListDto> allReviews = reviews.stream()
                    .map((review) -> ReviewMapper.mapToReviewGetAllReviews(review))
                    .collect(Collectors.toList());
            return allReviews;
        }
    }

    @Override
    @Cacheable(key = "'ReviewsOfBookId:' + #bookId", value = "reviewsOfBookId:")
    public GetAllReviewByBookId_Book<GetAllReviewByBookId_Reviews> getAllReviewsByIdBook(Long bookId) {
        List<Review> reviews = reviewRepository.findByBookId(bookId);

        if(reviews.isEmpty()){
            throw new ResourceNotFoundException("There is no any reviews for book id: "+bookId);
        } else {
            List<GetAllReviewByBookId_Reviews> getReviewsByBookId = reviews.stream()
                    .map((review) -> ReviewMapper.mapToGetAllReviewByBookId_ReviewsDto(review))
                    .collect(Collectors.toList());

            GetAllReviewByBookId_Book<GetAllReviewByBookId_Reviews> getAllReviewByBookId = new  GetAllReviewByBookId_Book<>();
            getAllReviewByBookId.setBook(reviews.get(0).getBook());
            getAllReviewByBookId.setReviews(getReviewsByBookId);

            return getAllReviewByBookId;
        }
    }

    @Override
    @Cacheable(key = "'ReviewId:' + #reviewId", value = "reviewById:")
    public ReviewDto getReviewDetail(Long reviewId) {
        Review review = reviewRepository.findById(reviewId).orElseThrow(
                () -> new ResourceNotFoundException("Review is not Exist with id: "+reviewId)
        );
        return ReviewMapper.mapToReviewDto(review);
    }

    @Override
    @CacheEvict(allEntries = true, value = "reviews:")
    public ReviewDto addReview(Long bookId, ReviewDto reviewDto) {
        String username = currentUser.currentUsername();

        return bookRepository.findById(bookId).map(book -> {
            Review review = ReviewMapper.mapToReview(reviewDto);
            review.setBook(book);
            review.setUserId(username);
            Review addedReview = reviewRepository.save(review);
            return ReviewMapper.mapToReviewDto(addedReview);
        }).orElseThrow(() -> new RuntimeException("Failed added review, caused not found book with id: "+bookId));
    }

    @Override
    @CachePut(key = "'ReviewId:' + #reviewId", value = "reviewById:")
    public ReviewDto updateReview(Long reviewId, ReviewEditDto reviewReq) {
        Review review = reviewRepository.findById(reviewId).orElseThrow(
                () -> new ResourceNotFoundException("Review is not Exist with id: "+reviewId)
        );

        if(currentUser.isEqualsToCurrentUsername(review.getUserId()) == true){
            review.setUserId(currentUser.currentUsername()); //deleteSoon
            review.setReview(reviewReq.getReview());
            review.setRatingToTen(reviewReq.getRatingToTen());

            Review updatedReviewObj = reviewRepository.save(review);

            return ReviewMapper.mapToReviewDto(updatedReviewObj);
        } else {
            throw new RuntimeException("Only User "+review.getUserId()+" can update this Review.");
        }

    }

    @Override
    @CacheEvict(key = "'ReviewId:' + #reviewId", value = "reviewById:")
    public String deleteReviewById(Long reviewId) {
        Review review = reviewRepository.findById(reviewId).orElseThrow(
                () -> new ResourceNotFoundException("Review is not Exist with id: "+reviewId)
        );

        Boolean x = false;
        if(currentUser.isRoleAdmin() == true){
            x = true;
        } else {
            if(currentUser.isEqualsToCurrentUsername(review.getUserId()) == true){
                x = true;
            }
        }

        if(x == true){
            reviewRepository.delete(review);
            return "Review with id \'"+reviewId+"\' is deleted successfully!";
        } else {
            throw new RuntimeException("Only User "+review.getUserId()+" can update this Review or ADMIN.");
        }

    }
}
