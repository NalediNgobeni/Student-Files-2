package za.ac.cput.vehiclesystem.util;

public class Helper {


    public static boolean isValidString(String value) {
        return value != null && !value.trim().isEmpty();
    }


    public static boolean isValidEmail(String email) {
        if (!isValidString(email)) return false;
        return email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }


    public static boolean isValidMobile(String mobile) {
        if (!isValidString(mobile)) return false;
        return mobile.matches("^\\d{10}$");
    }


    public static boolean isPositiveDouble(double value) {
        return value > 0;
    }


    public static boolean isPositiveInt(int value) {
        return value > 0;
    }

}