/*
Helper.Java (Helper Class)
Author: Sibiya SE
Date: 17 December 2026
 */
package mpt.gov.za.util;

public class Helper {

    // Static boolean method to check empty fields.
    public static boolean isNullorEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        return !email.endsWith("@mpg.gov.za");
    }

    // Check if correct department name was inserted.
    public static boolean isValidDepartment(String department) {
        return !department.matches("Provincial Treasury");
    }
}
