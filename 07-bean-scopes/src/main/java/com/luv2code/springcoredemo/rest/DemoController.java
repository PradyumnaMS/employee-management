package com.luv2code.springcoredemo.rest;

import com.luv2code.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private Coach mycoach;
    private Coach anothercoach;


    //    autowire annotation tells spring to inject a dependency
    @Autowired
    public DemoController(
            @Qualifier("cricketCoach") Coach thecoach,
            @Qualifier("cricketCoach") Coach theAnothercoach
            ) {
        System.out.println("In constructor: " + getClass().getSimpleName());
        mycoach = thecoach;
        anothercoach = theAnothercoach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout() {
        return mycoach.getDailyWorkout();
    }

    @GetMapping("/check")
    public String check() {
        return "Comparing beans: mycoach == anothercoach, " + (mycoach == anothercoach);
    }




}


//    @Autowired
//    public setCoach(Coach mycoach) {
//        this.mycoach = mycoach;
//    }

// webbrower - /dailyworkout - DemoController - getDailyWorkout() - Coach
// webbrower - practise fast - DemoController - practise fast     - Coach