package com.example.gamingcafe.repository;

import com.example.gamingcafe.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
}
