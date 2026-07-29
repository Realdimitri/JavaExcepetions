package com.dimitri.exceptions.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/division")
public class Operation {
    @GetMapping
    public String devision(@RequestParam String number) {

            int value = Integer.parseInt(number);
            int division = 20 / value;
            number.length();
            return "Result of division is " + division;

        }
    }

    @RestController
    class NullObject {
        @GetMapping("/null")
        public String nullObject() {
            String str = "null";
            str.length();

            return "Variable with  a null value";
        }
    }