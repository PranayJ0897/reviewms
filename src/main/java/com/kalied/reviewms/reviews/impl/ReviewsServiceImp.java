package com.kalied.reviewms.reviews.impl;


import com.kalied.reviewms.reviews.Reviews;
import com.kalied.reviewms.reviews.ReviewsRepository;
import com.kalied.reviewms.reviews.ReviewsService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewsServiceImp implements ReviewsService {


    ReviewsRepository reviewsRepository;


    public ReviewsServiceImp(ReviewsRepository reviewsRepository) {
        this.reviewsRepository = reviewsRepository;
    }

    @Override
    public List<Reviews> findAll(Long companyId) {
        return reviewsRepository.findAllByCompanyId(companyId);
    }

    @Override
    public String createReview(Long companyId, Reviews reviews) {
        if (companyId != null && reviews != null) {
            //company found review can be created
            reviews.setCompanyId(companyId);
            reviewsRepository.save(reviews);
            return "Review added successfully!";
        } else {
            return "Company not found!";
        }
    }

    @Override
    public Reviews findById( Long reviewId) {
        return  reviewsRepository.findById(reviewId).orElse(null);


    }

    @Override
    public boolean updateReview( Long reviewId, Reviews reviews) {
        Optional<Reviews> reviewsOptional = reviewsRepository.findById(reviewId);
            if (reviewsOptional.isPresent()) {
                Reviews reviewsUpdated = reviewsOptional.get();
                reviewsUpdated.setTitle(reviews.getTitle());
                reviewsUpdated.setDescription(reviews.getDescription());
                reviewsRepository.save(reviewsUpdated);
                return true;
            } else {
                return false;
            }

    }

    @Override
    public boolean deleteReviews(Long reviewId) {
        Optional<Reviews> reviewsOptional = reviewsRepository.findById(reviewId);
        if (reviewsOptional.isPresent()) {
            reviewsRepository.deleteById(reviewId);
            return true;
        } else {
            return false;
        }
    }
}
