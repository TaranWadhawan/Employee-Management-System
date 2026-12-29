package com.company.portal.web;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;

/** Raw values typed on the registration page. */
public class RegistrationForm {

    private String name;
    private String dateOfBirth;
    private String gender;
    private String address;
    private String state;
    private String city;
    private String loginId;
    private String password;
    private String confirmPassword;

    /** Parses yyyy-MM-dd strictly; null when the text is not a real date. */
    public Date parsedDateOfBirth() {
        if (dateOfBirth == null || !dateOfBirth.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return null;
        }
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        format.setLenient(false);
        return format.parse(dateOfBirth, new ParsePosition(0));
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getLoginId() { return loginId; }
    public void setLoginId(String loginId) { this.loginId = loginId; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}
