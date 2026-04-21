package com.attraction.session12bai05.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class Doctor {
    private Integer doctorId;
    private String name;
    private String specialty;
    private Integer yearsExperience;
    private String phone;
    private String address;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    private String avatar;

    public Doctor() {
    }

    public Doctor(Integer doctorId, String name, String specialty, Integer yearsExperience,
                  String phone, String address, LocalDate startDate, String avatar) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialty = specialty;
        this.yearsExperience = yearsExperience;
        this.phone = phone;
        this.address = address;
        this.startDate = startDate;
        this.avatar = avatar;
    }

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = doctorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public Integer getYearsExperience() {
        return yearsExperience;
    }

    public void setYearsExperience(Integer yearsExperience) {
        this.yearsExperience = yearsExperience;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}

