/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nnasreen
 */

import java.time.LocalDate;

public class InputValidator {

    // Check whether text is empty
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    // Validate event date
    public static boolean isValidDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Validate ticket price
    public static boolean isValidPrice(String price) {
        try {
            double value = Double.parseDouble(price);
            return value >= 0;
        } catch (Exception e) {
            return false;
        }
    }

    // Validate festival duration
    public static boolean isValidDuration(String duration) {
        try {
            int value = Integer.parseInt(duration);
            return value > 0;
        } catch (Exception e) {
            return false;
        }
    }
}

