package com.sharavan.restaurant.services;

import com.sharavan.restaurant.domain.GeoLocation;
import com.sharavan.restaurant.domain.entities.Address;

public interface GeoLocationService {
    GeoLocation geoLocate(Address address);
}
