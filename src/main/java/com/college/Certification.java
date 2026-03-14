package com.college;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 31862;
    private String name = "FSAD Course";
    private String date = "20-01-2026";

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }
}