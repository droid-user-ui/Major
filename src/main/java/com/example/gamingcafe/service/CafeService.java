package com.example.gamingcafe.service;

import com.example.gamingcafe.model.Cafe;
import com.example.gamingcafe.model.User;

import java.util.List;
import java.util.Optional;

public interface CafeService {
    Cafe createCafe(Cafe cafe, User owner);
    Optional<Cafe> getCafeById(Long id);
    List<Cafe> getAllCafes();
    List<Cafe> getCafesByOwner(User owner);
    Cafe updateCafe(Cafe cafe);
}
