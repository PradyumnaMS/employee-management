package com.luv2code.springcoredemo.rest;

import com.luv2code.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    //    autowire annotation tells spring to inject a dependency
    @Autowired
    private Coach mycoach;

    @GetMapping("/dailyworkout")
    public String getDailyWorkout() {
        return mycoach.getDailyWorkout();
    }
}

// webbrower - /dailyworkout - DemoController - getDailyWorkout() - Coach
// webbrower - practise fast - DemoController - practise fast     - Coach