package com.project.airbnb_App.service;


import com.project.airbnb_App.dto.HotelDto;
import com.project.airbnb_App.dto.HotelSearchRequest;
import com.project.airbnb_App.entity.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories(Room room);

    Page<HotelDto> searchHotels(HotelSearchRequest hotelSearchRequest);

}
