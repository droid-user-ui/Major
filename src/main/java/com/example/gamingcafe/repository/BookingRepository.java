package com.example.gamingcafe.repository;

import com.example.gamingcafe.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
