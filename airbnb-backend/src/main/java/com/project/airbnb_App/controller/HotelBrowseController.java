package com.project.airbnb_App.controller;

import com.project.airbnb_App.dto.HotelDto;
import com.project.airbnb_App.dto.HotelInfoDto;
import com.project.airbnb_App.dto.HotelSearchRequest;
import com.project.airbnb_App.service.HotelService;
import com.project.airbnb_App.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/hotels")
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelDto>> searchHotels(@RequestBody HotelSearchRequest hotelSearchRequest) {
        Page<HotelDto> page = inventoryService.searchHotels(hotelSearchRequest);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{hotelId}/info")
    public ResponseEntity<HotelInfoDto> getHotelInfo(@PathVariable Long hotelId){
        return  ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));
    }

}
