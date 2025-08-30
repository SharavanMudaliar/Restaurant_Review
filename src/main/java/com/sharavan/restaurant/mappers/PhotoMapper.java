package com.sharavan.restaurant.mappers;

import com.sharavan.restaurant.domain.dtos.PhotoDto;
import com.sharavan.restaurant.domain.entities.Photo;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PhotoMapper {

    PhotoDto toDto(Photo photo);

}
