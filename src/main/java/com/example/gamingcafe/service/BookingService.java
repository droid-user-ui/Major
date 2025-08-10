package com.example.gamingcafe.service;

import com.example.gamingcafe.model.Booking;
import com.example.gamingcafe.model.Device;
import com.example.gamingcafe.model.User;

import java.io.IOException;
import java.time.LocalDateTime;

public interface BookingService {
    Booking createBooking(User user, Device device, LocalDateTime startTime, LocalDateTime endTime) throws IOException;
}
