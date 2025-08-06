package com.example.gamehub.controller;

import com.example.gamehub.domain.Booking;
import com.example.gamehub.domain.Cafe;
import com.example.gamehub.domain.User;
import com.example.gamehub.repository.BookingRepository;
import com.example.gamehub.repository.CafeRepository;
import com.example.gamehub.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;

@Controller
public class BookingController {

    private final BookingRepository bookingRepository;
    private final CafeRepository cafeRepository;
    private final UserRepository userRepository;

    public BookingController(BookingRepository bookingRepository, CafeRepository cafeRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.cafeRepository = cafeRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/booking")
    public String processBooking(@ModelAttribute("booking") Booking booking, @ModelAttribute("cafeId") Long cafeId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username);
        Cafe cafe = cafeRepository.findById(cafeId).orElse(null);

        if (user == null || cafe == null) {
            return "redirect:/";
        }

        booking.setUser(user);
        booking.setCafe(cafe);
        booking.setStartTime(LocalDateTime.now()); // Placeholder
        booking.setEndTime(LocalDateTime.now().plusHours(1)); // Placeholder

        if (cafe.getAvailablePcs() >= booking.getNumberOfPcs()) {
            cafe.setAvailablePcs(cafe.getAvailablePcs() - booking.getNumberOfPcs());
            cafeRepository.save(cafe);
            bookingRepository.save(booking);
            return "redirect:/cafe/" + cafeId + "?success";
        } else {
            return "redirect:/cafe/" + cafeId + "?error=Not enough PCs available";
        }
    }
}
