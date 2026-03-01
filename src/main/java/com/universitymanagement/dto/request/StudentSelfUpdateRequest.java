package com.universitymanagement.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StudentSelfUpdateRequest {

    private String phone;
    private String permanentAddress;

    private String nationality;
    private String ethnicity;
    private String religion;

    private String idCard;
    private LocalDate idCardDate;
    private String idCardPlace;

    private String email;
    private String gender; // nếu muốn sửa
}