package com.project.airbnb_App.dto;

import com.project.airbnb_App.entity.Booking;
import com.project.airbnb_App.entity.User;
import com.project.airbnb_App.entity.enums.Gender;
import lombok.Data;

import java.util.Set;

@Data
public class GuestDto {

    private Long id;

    private User user;

    private String name;

    private Gender gender;

    private Integer age;

    private Set<Booking> bookings;

}
