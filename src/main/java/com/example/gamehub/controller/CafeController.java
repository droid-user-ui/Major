package com.example.gamehub.controller;

import com.example.gamehub.repository.CafeRepository;
import org.springframework.stereotype.Controller;
import com.example.gamehub.repository.CafeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CafeController {

    private final CafeRepository cafeRepository;

    public CafeController(CafeRepository cafeRepository) {
        this.cafeRepository = cafeRepository;
    }

    @GetMapping("/")
    public String home(Model model, @RequestParam(required = false) String name, @RequestParam(required = false) String location) {
        model.addAttribute("cafes", cafeRepository.findByNameAndLocation(name, location));
        return "index";
    }

    @GetMapping("/cafe/{id}")
    public String cafeDetails(@PathVariable Long id, Model model) {
        model.addAttribute("cafe", cafeRepository.findById(id).orElse(null));
        return "cafe-details";
    }
}
