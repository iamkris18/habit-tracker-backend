package com.krishna.habit_tracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/habbit")
public class HabbitController {

    @PostMapping("/save")
    public ResponseEntity<String> saveHabit() {

        System.out.println("Save API called");

        return ResponseEntity.ok("Saved Successfully");
    }
}
