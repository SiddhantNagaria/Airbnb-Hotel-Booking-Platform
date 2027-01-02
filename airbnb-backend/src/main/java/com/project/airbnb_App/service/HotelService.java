package com.project.airbnb_App.service;

import com.project.airbnb_App.dto.HotelDto;
import com.project.airbnb_App.dto.HotelInfoDto;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hotelDTO);

    HotelDto getHotelById(Long hotelId);

    HotelDto updateHotelById(Long id, HotelDto hotelDto);

    void deleteHotelById(Long hotelId);

    void activateHotel(Long hotelId);

    HotelInfoDto getHotelInfoById(Long hotelId);

}
