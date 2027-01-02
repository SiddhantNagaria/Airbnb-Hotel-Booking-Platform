package com.project.airbnb_App.repository;

import com.project.airbnb_App.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}