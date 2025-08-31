package com.yash.service;

import java.util.List;

import com.yash.exception.ProductException;
import com.yash.model.Review;
import com.yash.model.User;
import com.yash.request.ReviewRequest;

public interface ReviewService {

	public Review createReview(ReviewRequest req, User user) throws ProductException;
	
	public List<Review> getAllReview(Long productId);
	
}