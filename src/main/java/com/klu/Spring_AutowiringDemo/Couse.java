package com.klu.Spring_AutowiringDemo;

import org.springframework.stereotype.Component;

@Component
public class Couse {

    private String courseName = "Spring Framework";

    @Override
    public String toString() {
        return courseName;
    }
}