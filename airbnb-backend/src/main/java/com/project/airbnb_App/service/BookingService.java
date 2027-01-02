package com.project.airbnb_App.service;

import com.project.airbnb_App.dto.BookingDto;
import com.project.airbnb_App.dto.BookingRequest;
import com.project.airbnb_App.dto.GuestDto;

import java.util.List;

public interface BookingService {

    BookingDto initializeBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);
}
