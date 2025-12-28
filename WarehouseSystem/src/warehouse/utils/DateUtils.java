package warehouse.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtils{
    public static boolean isValidDateTime(String dateTime) {
        if (dateTime == null || dateTime.isEmpty()){
            return false;
        }

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime.parse(dateTime, formatter);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}