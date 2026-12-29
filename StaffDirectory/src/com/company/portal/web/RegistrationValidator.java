package com.company.portal.web;

import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.company.portal.model.Gender;
import com.company.portal.service.LocationService;
import com.company.portal.service.UserService;
import com.company.portal.util.LoginIds;

/** Server-side rules. The browser checks the same things, but only this is trusted. */
@Component
public class RegistrationValidator implements Validator {

    private static final String NAME_PATTERN = "[\\p{L}][\\p{L}\\p{M} .'\\-]{1,59}";
    private static final String LOGIN_PATTERN = "[a-z][a-z0-9_.]{3,29}";

    @Autowired
    private UserService userService;

    @Autowired
    private LocationService locations;

    @Override
    public boolean supports(Class<?> type) {
        return RegistrationForm.class.equals(type);
    }

    @Override
    public void validate(Object target, Errors errors) {
        RegistrationForm f = (RegistrationForm) target;

        if (!trim(f.getName()).matches(NAME_PATTERN)) {
            errors.rejectValue("name", "name", "Enter your name using 2 to 60 letters.");
        }
        checkDateOfBirth(f, errors);
        if (!isGender(f.getGender())) {
            errors.rejectValue("gender", "gender", "Choose a gender.");
        }
        int addressLength = trim(f.getAddress()).length();
        if (addressLength < 5 || addressLength > 200) {
            errors.rejectValue("address", "address", "Address must be 5 to 200 characters.");
        }
        if (locations.getCities(f.getState()).isEmpty()) {
            errors.rejectValue("state", "state", "Choose a state.");
        } else if (!locations.getCities(f.getState()).contains(f.getCity())) {
            errors.rejectValue("city", "city", "Choose a city in that state.");
        }

        String loginId = LoginIds.normalise(f.getLoginId());
        if (!loginId.matches(LOGIN_PATTERN)) {
            errors.rejectValue("loginId", "loginId",
                    "4 to 30 characters: start with a letter, then letters, digits, . or _");
        } else if (userService.isLoginIdTaken(loginId)) {
            errors.rejectValue("loginId", "taken", "That login id is already taken.");
        }

        String password = f.getPassword() == null ? "" : f.getPassword();
        if (password.length() < 8 || password.length() > 64
                || !password.matches(".*[A-Za-z].*") || !password.matches(".*\\d.*")) {
            errors.rejectValue("password", "password", "Use 8 to 64 characters with a letter and a number.");
        }
        if (!password.equals(f.getConfirmPassword())) {
            errors.rejectValue("confirmPassword", "confirm", "Passwords do not match.");
        }
    }

    private void checkDateOfBirth(RegistrationForm f, Errors errors) {
        Date dob = f.parsedDateOfBirth();
        if (dob == null) {
            errors.rejectValue("dateOfBirth", "dob", "Enter a valid date of birth.");
            return;
        }
        Calendar youngest = Calendar.getInstance();
        youngest.add(Calendar.YEAR, -18);
        Calendar oldest = Calendar.getInstance();
        oldest.add(Calendar.YEAR, -100);
        if (dob.after(youngest.getTime()) || dob.before(oldest.getTime())) {
            errors.rejectValue("dateOfBirth", "age", "Age must be between 18 and 100.");
        }
    }

    private static boolean isGender(String value) {
        for (Gender g : Gender.values()) {
            if (g.name().equals(value)) {
                return true;
            }
        }
        return false;
    }

    private static String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
