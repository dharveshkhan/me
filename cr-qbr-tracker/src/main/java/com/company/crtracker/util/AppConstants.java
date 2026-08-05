package com.company.crtracker.util;

import java.util.Arrays;
import java.util.List;

public final class AppConstants {

    private AppConstants() {}

    public static final List<String> QBR_OPTIONS = List.of("QBR1", "QBR2", "QBR3", "QBR4");

    public static final List<String> TRIBE_OPTIONS = List.of(
            "Digital", "WBU", "EBU", "CBU", "Enterprise", "Platform", "Other"
    );

    public static final List<String> STATUS_OPTIONS = Arrays.asList(
            "BRSD Pending",
            "BRSD Completed",
            "Design In Progress",
            "Design Completed",
            "Development In Progress",
            "Development Completed",
            "SIT In Progress",
            "SIT Completed",
            "UAT In Progress",
            "UAT Completed",
            "Ready for Go-Live",
            "Live",
            "On Hold",
            "Cancelled"
    );

    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_USER = "USER";
    public static final String SESSION_USER = "loggedInUser";

    public static final List<String> COMPLETED_STATUSES = List.of("Live", "Cancelled");
}
