package com.universitymanagement.dto.request;

import com.universitymanagement.model.Gender;

import java.time.LocalDate;

public class CreateLecturerRequest {

    public String lecturerId;     // mã GV
    public String email;
    public String fullName;
    public LocalDate dob;
    public String phone;

    public Gender gender;

    public String nationality;
    public String ethnicity;
    public String religion;

    public String idCard;
    public LocalDate idCardDate;
    public String idCardPlace;

    public String hometown;
    public String permanentAddress;

    public String academicRank;   // Cử nhân, ThS, TS, PGS, GS

    public String departmentId;   // chỉ gửi ID, không gửi cả object
    public String userUsername;
}
