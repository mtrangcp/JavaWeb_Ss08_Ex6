package com.btvn.ex6.model;

import com.btvn.ex6.validator.MedCode;
import jakarta.validation.constraints.*;

public class BookingDto {

    @NotBlank(message = "Tên không được để trống")
    private String patientName;

    @NotNull
    @Min(value = 0, message = "Tuổi phải >= 0")
    private Integer age;

    @NotNull(message = "Mã khoa không được để trống")
    @MedCode
    private String departmentCode;

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}
