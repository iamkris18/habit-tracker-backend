package com.krishna.habit_tracker.dto;

import lombok.Data;

import java.util.List;

@Data
public class HabbitRequestDto {
    private String name;

    private List<Integer> completedDays;
}
