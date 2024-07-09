package edu.wgu.d387_sample_code.internationalization;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;

public class TimeZone {
    ZoneId zEastern=ZoneId.of("America/New_York");
    ZoneId zUTC=ZoneId.of("UTC");
    ZoneId zMountain=ZoneId.of("US/Mountain");
    ZoneId zoneId=ZoneId.systemDefault();

    public static List<String> timeZones = new ArrayList<>();

    public List<String> getTimeZone() {
        LocalDateTime localDateTime = LocalDateTime.now();
        ZonedDateTime zonedDateTime = localDateTime.atZone(zoneId);
        ZonedDateTime zonedDateTimeEastern = zonedDateTime.withZoneSameInstant(zEastern);
        LocalDateTime localDateTimeEastern = zonedDateTimeEastern.toLocalDateTime();
        timeZones.add("EST : " + DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT)
                .format(localDateTimeEastern));
        ZonedDateTime zonedDateTimeUTC = zonedDateTime.withZoneSameInstant(zUTC);
        LocalDateTime localDateTimeUTC = zonedDateTimeUTC.toLocalDateTime();
        timeZones.add("UTC : " + DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT)
                .format(localDateTimeUTC));
        ZonedDateTime zonedDateTimeMountain = zonedDateTime.withZoneSameInstant(zMountain);
        LocalDateTime localDateTimeMountain = zonedDateTimeMountain.toLocalDateTime();
        timeZones.add("MST : " + DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT)
                .format(localDateTimeMountain));
        System.out.println(timeZones);
        return timeZones;
        }
    }

