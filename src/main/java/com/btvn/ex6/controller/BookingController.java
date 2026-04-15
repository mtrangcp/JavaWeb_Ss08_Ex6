package com.btvn.ex6.controller;

import com.btvn.ex6.model.BookingDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("booking", new BookingDto());
        return "booking-form";
    }

    @PostMapping("/add")
    public String submit(
            @Valid @ModelAttribute("booking") BookingDto booking,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "booking-form";
        }

        System.out.println("Đặt khám thành công");

        return "booking-form";
    }
}