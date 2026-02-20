package com.quiz.constants;

public final class RegexPatterns {

    private RegexPatterns(){}

    public static final String REGEX_EMAIL = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    public static final String REGEX_MOBILE = "^\\+91\\d{10}$";
    public static final String REGEX_PASSWORD = "^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+{}\\[\\]:;<>,.?~\\\\/\\-]).{8,20}$";
    public static final String REGEX_EMPTY = "^$";
    public static final String REGEX_OTP = "^\\d{6}$";
    public static final String REGEX_LETTERS_AND_SPACES = "^[a-zA-Z ]+$";
    public static final String REGEX_LETTERS_NUMBERS_HYPHEN = "^[a-zA-Z0-9-]+$";
    public static final String REGEX_ONLY_LETTERS = "^[a-zA-Z]+$";
    public static final String REGEX_OFFICE_NUMBER = "^$|^\\d{10,15}$";
    public static final String REGEX_LETTERS_NUMBERS_UNDERSCORE = "^[a-zA-Z0-9_]+$";
    public static final String REGEX_IP_ADDRESS = "^$|^(?:(?:25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]?\\d)(?:\\.(?!$)|$)){4}$";
    public static final String REGEX_BLOOD_GROUP = "^(A|B|AB|O)[+-]$";
    public static final String REGEX_ADDRESS = "^[A-Za-z0-9\\s,./#\\-()&':]+$";
    public static final String REGEX_ONLY_NUMBERS = "^[0-9]+$";
    public static final String REGEX_AADHAAR_NUMBER = "\\b\\d{4}\\s?\\d{4}\\s?\\d{4}\\b";
    public static final String REGEX_PAN_NUMBER = "\\b[A-Z]{5}[0-9]{4}[A-Z]\\b";
    public static final String REGEX_IFSC_CODE = "^[A-Z]{4}0[A-Z0-9]{6}$";
    public static final String REGEX_LOCATION = "^[A-Za-z\\s,]+$";
    public static final String REGEX_JOB_SKILL = "^[A-Za-z0-9\\s,()#.+-]+$";
    public static final String REGEX_LETTERS_NUMBERS = "^[a-zA-Z0-9]+$";
    public static final String REGEX_LETTERS_NUMBERS_AND_SPACES = "^[a-zA-Z0-9 ]+$";
    public static final String REGEX_ALPHA_NUMERIC = "^[A-Za-z0-9-]+$";
    public static final String REGEX_MODEL = "^[A-Za-z0-9 .\\-]+$";
    public static final String REGEX_SERIAL_NUMBER = "^[A-Za-z0-9\\-]+$";}
