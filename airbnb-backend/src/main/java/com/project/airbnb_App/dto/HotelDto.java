package com.project.airbnb_App.dto;

import com.project.airbnb_App.entity.HotelContactInfo;
import lombok.Data;

@Data
public class HotelDto {

    private Long id;

    private String name;

    private String city;

    private String[] photos;

    private String[] amenities;

    private Boolean active;

    private HotelContactInfo hotelContactInfo;

}
