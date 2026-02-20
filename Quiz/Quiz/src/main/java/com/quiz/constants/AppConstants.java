package com.quiz.constants;

public final class AppConstants {

    private AppConstants() {}

    // Status Codes
    public static final int STATUS_SUCCESS = 200;
    public static final int STATUS_CREATED = 201;
    public static final int STATUS_NO_CONTENT = 204;
    public static final int STATUS_BAD_REQUEST = 400;
    public static final int STATUS_UNAUTHORIZED = 401;
    public static final int STATUS_FORBIDDEN = 403;
    public static final int STATUS_NOT_FOUND = 404;
    public static final int STATUS_CONFLICT = 409;
    public static final int STATUS_INTERNAL_SERVER_ERROR = 500;

    // Success Messages
    public static final String MESSAGE_SUCCESS = "Completed successfully.";
    public static final String MESSAGE_CREATED = "%s created successfully.";
    public static final String MESSAGE_UPDATED = "Updated successfully.";
    public static final String MESSAGE_DELETED = "Deleted successfully.";
    public static final String MESSAGE_SENT = "Sent successfully.";
    public static final String MESSAGE_VERIFIED = "Verified successfully.";
    public static final String MESSAGE_UPDATED_SUCCESS = "%s updated successfully";
    public static final String MESSAGE_DELETED_SUCCESS = "%s deleted successfully.";
    public static final String ADDED_SUCCESSFULLY = "%s added successfully";

    // Error Messages
    public static final String MESSAGE_ERROR = "An unexpected error occurred.";
    public static final String MESSAGE_UNAUTHORIZED = "Unauthorized access.";
    public static final String MESSAGE_FORBIDDEN = "You do not have permission to access this resource.";
    public static final String MESSAGE_NOT_FOUND = "The requested resource was not found.";
    public static final String MESSAGE_CONFLICT = "A conflict occurred with the existing resource.";
    public static final String MESSAGE_BAD_REQUEST = "Invalid request data.";
    public static final String MESSAGE_INTERNAL_SERVER_ERROR = "An internal server error occurred.";
    public static final String MESSAGE_REQUIRED = "ALL FIELDS ARE REQUIRED";
    public static final String MESSAGE_FIELD_REQUIRED = "%s is required.";
    public static final String MESSAGE_EXISTS = "%s already exists.";
    public static final String NOT_FOUND = "%s not found.";
    public static final String MESSAGE_ERROR_CREATING = "Error creating %s";
    public static final String MESSAGE_INVALID_OTP = "Invalid OTP.";
    public static final String MESSAGE_FAILED_TO_SEND_OTP = "Failed to send OTP.";
    public static final String MESSAGE_CREATE_AN_ACCOUNT_TO_LOGIN = "Create an account to login";

    // Custom Messages
    public static final String MESSAGE_USER_NOT_FOUND = "User not found.";
    public static final String MESSAGE_INVALID_INPUT = "Invalid input provided.";
    public static final String MESSAGE_VERIFY_MOBILE_AND_EMAIL = "Both mobile number and email must be verified.";
    public static final String MESSAGE_INVALID_MOBILE_AND_EMAIL = "Invalid Mobile number or Email provided.";
    public static final String MESSAGE_INVALID_CREDENTIALS = "Invalid credentials.";
    public static final String MESSAGE_ACCESS_DENIED = "Access denied.";
    public static final String MESSAGE_INVALID = "Invalid %s provided.";
    public static final String PAGE_ERROR_INDEX = "Page index must not be less than zero";
    public static final String PAGE_ERROR_SIZE = "Page size must not be less than one";
    public static final String PAGE_ERROR_SORT = "Page sort must not be null";
    public static final String PAGE_ERROR_DIRECTION = "Page direction must not be null";
    public static final String MESSAGE_ORGANIZATION_DATABASE_UNAVAILABLE = "Database is unavailable.";
    public static final String MESSAGE_DUPLICATE_ENTRY = "Duplicate entry detected.";
    public static final String MESSAGE_VALIDATION_FAILED = "Validation failed. Please check your input.";
    public static final String MESSAGE_OPERATION_FAILED = "The requested operation could not be completed.";
    public static final String MESSAGE_UPLOAD_CLEAR_DOCUMENT = "Please upload a clear document.";
    public static final String MESSAGE_PASSWORD_DO_NOT_MATCH = "Passwords do not match";
    public static final String MESSAGE_NEW_PASSWORD_DO_NOT_MATCH = "New Passwords do not match";
    public static final String MESSAGE_SAME_AS_OLD_PASS = "New Password cannot be same as old password";

    //Email Constants
    public static final String EMAIL_SUBJECT = "Your OTP Code";
    public static final String EMAIL_BODY_DEFAULT = "Your One-Time Password (OTP) is: ";
    public static final String EMAIL_PASSWORD_CHANGE_SUBJECT = "Password changed successfully";
    public static final String EMAIL_PASSWORD_CHANGE_BODY = "Your password has been changed successfully. If not done by you please contact to the support team immediately.";
    public static final String MESSAGE_CHECK_IN_SUCCESS = "Checked in successfully.";
    public static final String MESSAGE_FETCH_SUCCESS = "Fetched successfully.";

    //validation messages
    public static final String VALIDATION_PASSWORD = "Password must be 8–20 characters long and contain at least one uppercase letter, one number, and one special character";
    public static final String VALIDATION_OTP = "OTP must contain only numbers";

    //bank
    public static final String ACCOUNT_NUMBER_DONT_MATCH = "Account Numbers don't match";
    public static final String ENCRYPTION_KEY_NOT_SET = "Encryption key not configured properly";

    public static final String MESSAGE_CREATE_AN_ORGANIZATION = "Create an organization first";
    public static final String MESSAGE_NO_EMPLOYEES_HIRED = "No employees hired";
    public static final String NOT_AN_EMPLOYEE = "User is not an employee";
    public static final String MESSAGE_ALREADY_CHECKED_IN = "You have already checked in today";
    public static final String MESSAGE_CHECK_IN_REQUIRED = "Please check in first to proceed";
    public static final String MESSAGE_ALREADY_CHECKED_OUT = "You have already checked out today";
    public static final String MESSAGE_CHECK_OUT_NOT_ALLOWED = "Please check in first before checking out";
    public static final String MESSAGE_NO_CHECK_IN_RECORD = "No check-in record found for today";
    public static final String MESSAGE_ENTER_CORRECT_DATE = "Date format is incorrect";
    public static final String START_DATE_AFTER_END_DATE = "Start date cannot be after end date";
    public static final String CANNOT_GENERATE_PAYSLIP_INACTIVE = "Cannot generate payslip for inactive employee";
    public static final String OVERLAPPING_DATES = "Overlapping dates exists";
    public static final String MESSAGE_INVALID_EMPLOYMENT_TYPE = "Invalid employment type of employee";
    public static final String MESSAGE_TEAM_IS_ALREADY_EMPTY = "Team is empty";


    public static final String MESSAGE_NO_ACTIVE_EMPLOYEES = "No active employees found in organization";
    public static final String MESSAGE_NOT_AN_EMPLOYEE_OF_THIS_ORG = "Employee not associated with this organization";
    public static final String MESSAGE_PERCENT_OF_PAYMENT_REMAINING = "Invalid percent provided, only %s percent of payment is remaining";

    //subscription
    public static final String SUBSCRIPTION_SUCCESSFULLY_COMPLETED = "Subscribed successfully";
    public static final String SUBSCRIPTION_UNSUCCESSFULL_CREATE_ORGANIZATION = "Create an organization first to subscribe";
    public static final String SUBSCRIPTION_UNSUCCESSFULL_ALREADY_SUBSCRIBED = "Already subscribed";

    //holiday
    public static final String NO_UPCOMING_HOLIDAY = "Holiday is still not announced";

    //user
    public static final String MESSAGE_USER_NOT_BELONG_TO_ORGANIZATION = "User does not belong to organization";

    //job
    public static final String MESSAGE_ACCESS_DENIED_TO_ORGANIZATION = "Access denied to organization";

    //Date
    public static final String MESSAGE_DATE_CANNOT_IN_PAST = "%s Date cannot be in the past";
    public static final String MESSAGE_DATE_CANNOT_IN_FEATURE = "%s Date cannot be in the future";

    //Message
    public static final String SENDER_OR_RECEIVER_NOT_ASSOCIATED_WITH_ORGANIZATION = "Sender or receiver not associated with organization";
    public static final String SENDER_AND_RECEIVER_CANNOT_BE_SAME = "Sender and receiver cannot be same";
    public static final String SENDER_NOT_ASSOCIATED_WITH_MESSAGE = "Sender not associated with message";
    public static final String SENDER_OR_RECEIVER_NOT_ASSOCIATED_WITH_MESSAGE = "Sender or receiver not associated with message";
    public static final String MESSAGE_UNABLE = "Massage Unavailable";
    public static final String MESSAGE_USER_NOT_IN_GROUP = "User not in group";
    public static final String ONLY_ADMIN_HAS_ACCESS = "Only admin has access";
    public static final String MESSAGE_ACCESS_DENIED_TO_GROUP = "Access denied to group";
    public static final String MESSAGE_CHECK_OUT_SUCCESS = "check out success";

}
