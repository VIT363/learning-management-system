package com.vitzemtsov.learningmanagementsystem.constants;

public final class ApiPaths {

    private ApiPaths() {
    }

    public static final String API_V1 = "/api/v1";

    public static final String COURSES   = API_V1 + "/courses";
    public static final String GROUPS    = API_V1 + "/groups";
    public static final String SCHEDULES = API_V1 + "/schedules";
    public static final String STUDENTS  = API_V1 + "/students";
    public static final String TEACHERS  = API_V1 + "/teachers";

    public static final String ID_PATH = "/{id}";

    public static final String GROUP_STUDENT_PATH = "/{groupId}/students/{studentId}";
    public static final String GROUPS_STUDENTS = GROUPS + GROUP_STUDENT_PATH;
}