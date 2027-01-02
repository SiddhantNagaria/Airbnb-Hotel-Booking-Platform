package com.project.airbnb_App.service.impl;

import com.project.airbnb_App.dto.HotelDto;
import com.project.airbnb_App.dto.HotelInfoDto;
import com.project.airbnb_App.dto.RoomDto;
import com.project.airbnb_App.entity.Hotel;
import com.project.airbnb_App.entity.Room;
import com.project.airbnb_App.exeption.ResourceNotFoundException;
import com.project.airbnb_App.repository.HotelRepository;
import com.project.airbnb_App.repository.RoomRepository;
import com.project.airbnb_App.service.HotelService;
import com.project.airbnb_App.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;
    private final RoomRepository roomRepository;

    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("Creating a new Hotel with name : {} ", hotelDto.getName());
        Hotel hotel = modelMapper.map(hotelDto, Hotel.class);
        hotel.setActive(false);
        hotel = hotelRepository.save(hotel);
        log.info("Created a new hotel with id : {}", hotel.getId());
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long hotelId) {
        log.info("Getting hotel with id : {} ", hotelId);
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(() ->
                new ResourceNotFoundException("Hotel with id: " + hotelId + " cannot be found")
        );
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public HotelDto updateHotelById(Long hotelId, HotelDto hotelDto) {
        log.info("Updating hotel with id : {} ", hotelId);
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(() ->
                new ResourceNotFoundException("Hotel with id: " + hotelId + " cannot be found")
        );
        modelMapper.map(hotelDto, hotel);
        hotel.setId(hotelId);
        hotelRepository.save(hotel);
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    @Transactional
    public void deleteHotelById(Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                () -> new ResourceNotFoundException("Hotel not found with ID: " + hotelId));
        for (Room room : hotel.getRooms()) {
            inventoryService.deleteAllInventories(room);
            roomRepository.deleteById(room.getId());
        }
        hotelRepository.deleteById(hotelId);
    }

    @Override
    @Transactional
    public void activateHotel(Long hotelId) {
        log.info("Activating hotel with id: {}", hotelId);
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                () -> new ResourceNotFoundException("Hotel with id: " + hotelId + " cannot be found"));
        if (Boolean.TRUE.equals(hotel.getActive())) {
            log.info("Hotel is already active");
            return;
        }
        hotel.setActive(true);
        log.info("Total rooms found: {}", hotel.getRooms().size());
        for (Room room : hotel.getRooms()) {
            log.info("Initializing inventory for room: {}", room.getId());
            inventoryService.initializeRoomForAYear(room);
        }
        log.info("Hotel activated successfully: {}", hotelId);
    }

    @Override
    public HotelInfoDto getHotelInfoById(Long hotelId) {
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with ID: " + hotelId));
        List<RoomDto> rooms = hotel.getRooms()
                .stream()
                .map(element -> modelMapper.map(element, RoomDto.class))
                .toList();
        return new HotelInfoDto(modelMapper.map(hotel, HotelDto.class), rooms);
    }

}
