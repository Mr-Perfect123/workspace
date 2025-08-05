package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String teachingStyle;
    private String danceSpecialty;
    private String availability;
    private String phoneNumber;

    public Instructor() {}

    public Instructor(String name, String teachingStyle, String danceSpecialty, String availability, String phoneNumber) {
        this.name = name;
        this.teachingStyle = teachingStyle;
        this.danceSpecialty = danceSpecialty;
        this.availability = availability;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTeachingStyle() {
        return teachingStyle;
    }

    public void setTeachingStyle(String teachingStyle) {
        this.teachingStyle = teachingStyle;
    }

    public String getDanceSpecialty() {
        return danceSpecialty;
    }

    public void setDanceSpecialty(String danceSpecialty) {
        this.danceSpecialty = danceSpecialty;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
