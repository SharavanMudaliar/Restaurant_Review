package com.sharavan.restaurant.mappers;

import com.sharavan.restaurant.domain.ReviewCreateUpdateRequest;
import com.sharavan.restaurant.domain.dtos.ReviewCreateUpdateRequestDto;
import com.sharavan.restaurant.domain.dtos.ReviewDto;
import com.sharavan.restaurant.domain.entities.Review;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReviewMapper {

    ReviewCreateUpdateRequest toReviewCreateUpdateRequest(ReviewCreateUpdateRequestDto dto);

    ReviewDto toDto(Review review);

}
