package com.kalied.reviewms.reviews;

import java.util.List;

public interface ReviewsService {

    List<Reviews> findAll(Long companyId);

    String createReview(Long companyId, Reviews reviews);

    Reviews findById( Long reviewId);

    boolean updateReview( Long reviewId, Reviews reviews);

    boolean deleteReviews( Long reviewId);

}
