package com.sharavan.restaurant.services.impl;

import com.sharavan.restaurant.domain.GeoLocation;
import com.sharavan.restaurant.domain.entities.Address;
import com.sharavan.restaurant.services.GeoLocationService;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class RandomIndianGeoLocationService implements GeoLocationService {

    private static final float MIN_LATITUDE = 6.554f;
    private static final float MAX_LATITUDE = 35.674f;
    private static final float MIN_LONGITUDE = 68.111f;
    private static final float MAX_LONGITUDE = 97.395f;
    @Override
    public GeoLocation geoLocate(Address address) {
        Random random = new Random();
        double latitude = MIN_LATITUDE + random.nextDouble() * (MAX_LATITUDE - MIN_LATITUDE);
        double longitude = MIN_LONGITUDE + random.nextDouble() * (MAX_LONGITUDE - MIN_LONGITUDE);

        return GeoLocation.builder()
                .latitude(latitude)
                .longitude(longitude)
                .build();
    }
}
