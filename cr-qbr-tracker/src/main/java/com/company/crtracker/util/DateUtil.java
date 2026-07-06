package com.company.crtracker.util;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

public final class DateUtil {

    private static final String DISPLAY_FORMAT = "dd-MMM-yyyy";
    private static final String INPUT_FORMAT = "yyyy-MM-dd";

    private DateUtil() {}

    public static java.util.Date toUtilDate(Object sqlDate) {
        if (sqlDate == null) {
            return null;
        }
        if (sqlDate instanceof Timestamp timestamp) {
            return new java.util.Date(timestamp.getTime());
        }
        if (sqlDate instanceof Date date) {
            return new java.util.Date(date.getTime());
        }
        if (sqlDate instanceof java.util.Date utilDate) {
            return utilDate;
        }
        return null;
    }

    public static java.util.Date getDate(ResultSet rs, String column) throws SQLException {
        return toUtilDate(rs.getObject(column));
    }

    public static String formatDisplay(java.util.Date date) {
        if (date == null) {
            return "";
        }
        return new SimpleDateFormat(DISPLAY_FORMAT, Locale.ENGLISH).format(date);
    }

    public static java.util.Date parseInput(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return new SimpleDateFormat(INPUT_FORMAT, Locale.ENGLISH).parse(value.trim());
        } catch (ParseException e) {
            return null;
        }
    }

    public static java.sql.Date toSqlDate(java.util.Date date) {
        if (date == null) {
            return null;
        }
        return new java.sql.Date(date.getTime());
    }
}
