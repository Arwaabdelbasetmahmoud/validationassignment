package com.aldrin.uservalidationassignment;

import java.time.LocalDate;
import java.util.Set;

public class UserValidation {

    // ---------------- Email ----------------
    public static boolean validate_email(String email) {
        if (email == null) return false;
        String e = email.trim();
        if (e.isEmpty()) return false;
        String pattern = "^[A-Za-z0-9._%+-]+@([A-Za-z0-9-]+\\.)+[A-Za-z]{2,}$";
        return e.matches(pattern);
    }

    // ---------------- Username ----------------
    public static boolean validate_username(String username) {
        if (username == null) return false;
        return username.matches("^[A-Za-z0-9_]{3,20}$");
    }

    // ---------------- Egyptian Phone Number ----------------
    public static boolean validate_phone_number(String phone) {
        if (phone == null) return false;
        if (phone.isEmpty()) return false;
        if (!phone.matches("^\\d+$")) return false;
        String localPattern = "^(010|011|012|015)\\d{8}$";
        String intlPattern  = "^20(10|11|12|15)\\d{8}$";
        return phone.matches(localPattern) || phone.matches(intlPattern);
    }

    // ---------------- Egyptian National ID ----------------
    public static boolean validate_national_id(String national_id) {
        if (national_id == null) return false;
        String s = national_id.trim();
        if (!s.matches("^\\d{14}$")) return false;
        int centuryDigit = s.charAt(0) - '0';
        if (centuryDigit != 2 && centuryDigit != 3) return false;
        int yy = Integer.parseInt(s.substring(1, 3));
        int mm = Integer.parseInt(s.substring(3, 5));
        int dd = Integer.parseInt(s.substring(5, 7));
        int year = (centuryDigit == 2 ? 1900 : 2000) + yy;
        try {
            LocalDate.of(year, mm, dd);
        } catch (Exception ex) {
            return false;
        }
        int gov = Integer.parseInt(s.substring(7, 9));
        return gov >= 1 && gov <= 88;
    }
}
