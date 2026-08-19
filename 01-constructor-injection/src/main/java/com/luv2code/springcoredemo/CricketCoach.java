package com.luv2code.springcoredemo;

import org.springframework.stereotype.Component;

// @component marks the class as spring bean,
// makes it available for dependency injection

@Component
public class CricketCoach implements Coach {

    @Override
    public String getDailyWorkout() {
        return "Practise fast bowling for 15mins";
    }
}
