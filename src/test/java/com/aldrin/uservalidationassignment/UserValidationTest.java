package com.aldrin.uservalidationassignment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserValidationTest {

    // ---------- Email ----------
    @Test void validEmail() {
        assertTrue(UserValidation.validate_email("user@example.com"));
    }

    @Test void invalidEmail_noAt() {
        assertFalse(UserValidation.validate_email("userexample.com"));
    }

    @Test void invalidEmail_noDomain() {
        assertFalse(UserValidation.validate_email("user@"));
    }

    @Test void invalidEmail_shortTLD() {
        assertFalse(UserValidation.validate_email("user@mail.c"));
    }

    @Test void emailWithSubdomain() {
        assertTrue(UserValidation.validate_email("user@mail.company.com"));
    }

    @Test void emailWithSpecialChars() {
        assertTrue(UserValidation.validate_email("arwa.abdelbaset_21@mail.co"));
    }

    @Test void emailUppercase() {
        assertTrue(UserValidation.validate_email("USER@MAIL.COM"));
    }

    @Test void emailWithSpace() {
        assertFalse(UserValidation.validate_email("user name@mail.com"));
    }

    @Test void emailEmpty() {
        assertFalse(UserValidation.validate_email(""));
    }

    @Test void emailNull() {
        assertFalse(UserValidation.validate_email(null));
    }

    // ---------- Username ----------
    @Test void validUsername() {
        assertTrue(UserValidation.validate_username("arwa_abdelbaset"));
    }

    @Test void shortUsername() {
        assertFalse(UserValidation.validate_username("ab"));
    }

    @Test void longUsername() {
        assertFalse(UserValidation.validate_username("arwaabdelbasetisaverylongusername"));
    }

    @Test void usernameWithSpaces() {
        assertFalse(UserValidation.validate_username("arwa abdelbaset"));
    }

    @Test void usernameWithSymbols() {
        assertFalse(UserValidation.validate_username("arwa@123"));
    }

    @Test void usernameWithDigits() {
        assertTrue(UserValidation.validate_username("arwaabdelbaset123"));
    }

    @Test void usernameEmpty() {
        assertFalse(UserValidation.validate_username(""));
    }

    @Test void usernameNull() {
        assertFalse(UserValidation.validate_username(null));
    }

    // ---------- Phone ----------
    @Test void vodafoneLocal() {
        assertTrue(UserValidation.validate_phone_number("01012345678"));
    }

    @Test void orangeLocal() {
        assertTrue(UserValidation.validate_phone_number("01234567890"));
    }

    @Test void etisalatLocal() {
        assertTrue(UserValidation.validate_phone_number("01198765432"));
    }

    @Test void weLocal() {
        assertTrue(UserValidation.validate_phone_number("01555555555"));
    }

    @Test void vodafoneWithCountryCode() {
        assertTrue(UserValidation.validate_phone_number("201012345678"));
    }

    @Test void orangeWithCountryCode() {
        assertTrue(UserValidation.validate_phone_number("201234567890"));
    }

    @Test void invalidPrefix() {
        assertFalse(UserValidation.validate_phone_number("01812345678"));
    }

    @Test void shortPhone() {
        assertFalse(UserValidation.validate_phone_number("0101234567"));
    }

    @Test void longPhone() {
        assertFalse(UserValidation.validate_phone_number("010123456789"));
    }

    @Test void phoneWithLetters() {
        assertFalse(UserValidation.validate_phone_number("01012abc678"));
    }

    @Test void phoneEmpty() {
        assertFalse(UserValidation.validate_phone_number(""));
    }

    @Test void phoneNull() {
        assertFalse(UserValidation.validate_phone_number(null));
    }

    // ---------- National ID ----------
    @Test void validNationalId() {
        assertTrue(UserValidation.validate_national_id("29812251234567"));
    }

    @Test void idTooShort() {
        assertFalse(UserValidation.validate_national_id("2981225123456"));
    }

    @Test void idTooLong() {
        assertFalse(UserValidation.validate_national_id("298122512345678"));
    }

    @Test void idWithLetters() {
        assertFalse(UserValidation.validate_national_id("2981225AB34567"));
    }

    @Test void idInvalidCentury() {
        assertFalse(UserValidation.validate_national_id("19812251234567"));
    }

    @Test void idInvalidMonth() {
        assertFalse(UserValidation.validate_national_id("29813251234567"));
    }

    @Test void idInvalidDay() {
        assertFalse(UserValidation.validate_national_id("29812323234567"));
    }

    @Test void idInvalidGovernorate() {
        assertFalse(UserValidation.validate_national_id("29812380034567"));
    }

    @Test void idEmpty() {
        assertFalse(UserValidation.validate_national_id(""));
    }

    @Test void idNull() {
        assertFalse(UserValidation.validate_national_id(null));
    }
}
