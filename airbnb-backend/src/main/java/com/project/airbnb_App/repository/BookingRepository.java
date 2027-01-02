package com.project.airbnb_App.repository;

import com.project.airbnb_App.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
