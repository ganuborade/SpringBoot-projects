package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.constraints.Pattern;

@Controller
@RequestMapping("/hotel")
@Validated
public class HotelController {

    @RequestMapping("/validate")
    public String register(
            @RequestParam("rooms") 
            @Pattern(regexp = "\\d+", message = "Rooms must be a valid number")
            String rooms) {
        return "register";
    }
}
