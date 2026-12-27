package com.project.airbnb_App.service;


import com.project.airbnb_App.entity.Room;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteFutureInventories(Room room);


}
