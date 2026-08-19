package com.luv2code.springcoredemo.rest;

import com.luv2code.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private Coach mycoach;

    //    autowire annotation tells spring to inject a dependency
    @Autowired
    public DemoController(Coach thecoach) {
        mycoach = thecoach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout() {
        return mycoach.getDailyWorkout();
    }
}


//    @Autowired
//    public DemoController(Coach mycoach) {
//        this.mycoach = mycoach;
//    }

// webbrower - /dailyworkout - DemoController - getDailyWorkout() - Coach
// webbrower - practise fast - DemoController - practise fast     - Coach