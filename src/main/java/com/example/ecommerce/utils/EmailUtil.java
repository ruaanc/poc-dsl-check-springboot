package com.example.ecommerce.utils;

import com.example.ecommerce.annotation.Check;

import java.util.regex.Pattern;

public class EmailUtil {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$",
            Pattern.CASE_INSENSITIVE
    );

    private EmailUtil() {
    }

    /**
     * Checks if the given string is a valid email address.
     *
     * @param email the string to be validated
     * @return {@code true} if the email is valid according to the defined pattern;
     *         {@code false} if it is null, blank, or does not match the pattern
     *
     * @implNote This validation uses a simplified regular expression that covers
     *           most valid email formats. For more comprehensive validation,
     *           consider using libraries like Apache Commons Validator.
     *
     * @see <a href="https://www.ietf.org/rfc/rfc5322.txt">RFC 5322</a> – Email format standard
     */
    @Check(validation = "check-expect %s true", args = {"user@gmail.com"})
    @Check(validation = "check-expect %s false", args = {"user@gmail"})
//    @Check(validation = "check-expect %s true", args = {"user@gmail"})
    public static boolean isValidEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Masks an email address by hiding part of the local-part (before '@').
     * Example: "example@gmail.com" -> "ex*****@gmail.com"
     *
     * If the email format is invalid or too short, returns the original email.
     *
     * @param email the original email address (non-null)
     * @return a masked email string with part of the local-part replaced by asterisks
     */
    @Check(validation = "check-expect %s 'us**@gmail.com'", args = {"user@gmail.com"})
    public static String maskEmail(String email) {
        if (email == null || !email.contains("@")) {
            return email;
        }

        String[] parts = email.split("@", 2);
        String local = parts[0];
        String domain = parts[1];

        if (local.length() <= 2) {
            return "***@" + domain;
        }

        String visiblePart = local.substring(0, 2);
        String maskedPart = "*".repeat(local.length() - 2);

        return visiblePart + maskedPart + "@" + domain;
    }

}
