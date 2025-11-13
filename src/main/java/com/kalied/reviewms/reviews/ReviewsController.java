package com.kalied.reviewms.reviews;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewsController {

    ReviewsService reviewsService;

    public ReviewsController(ReviewsService reviewsService) {
        this.reviewsService = reviewsService;
    }

    @PostMapping()
    private ResponseEntity<String> addReview(@RequestParam Long companyId, @RequestBody Reviews reviews) {
        return new ResponseEntity<>(reviewsService.createReview(companyId, reviews), HttpStatus.CREATED);
    }

    @GetMapping()
    private ResponseEntity<List<Reviews>> findAll(@RequestParam Long companyId) {
        return new ResponseEntity<>(reviewsService.findAll(companyId), HttpStatus.OK);
    }

    @GetMapping("/{reviewId}")
    private ResponseEntity<Reviews> findByReviewId( @PathVariable Long reviewId) {
        Reviews reviews = reviewsService.findById( reviewId);
        if (reviews != null) {
            return new ResponseEntity<>(reviews, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{reviewId}")
    private ResponseEntity<String> updateReview( @PathVariable Long reviewId, @RequestBody Reviews reviews) {
        boolean isUpdated = reviewsService.updateReview( reviewId, reviews);
        if (isUpdated)
            return new ResponseEntity<>("Review updated successfully!", HttpStatus.OK);
        else
            return new ResponseEntity<>("Review not found!", HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/{reviewId}")
    private ResponseEntity<String> deleteReview( @PathVariable Long reviewId) {
        boolean isDeleted = reviewsService.deleteReviews( reviewId);
        if (isDeleted) {
            return new ResponseEntity<>("Review Deleted Successfully!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Review Not Deleted!", HttpStatus.NOT_FOUND);
        }
    }

}
