package com.yash.service;


import java.util.List;

import com.yash.exception.ProductException;
import com.yash.model.Rating;
import com.yash.model.User;
import com.yash.request.RatingRequest;

public interface RatingService {

	public Rating createRating(RatingRequest req, User user) throws ProductException;
	
	public List<Rating> getProductsRating(Long productId);
	
}