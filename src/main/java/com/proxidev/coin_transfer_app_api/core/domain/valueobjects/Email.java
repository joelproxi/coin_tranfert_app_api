package com.proxidev.coin_transfer_app_api.core.domain.valueobjects;
import java.util.regex.Pattern;

public class Email {
    private String value;

    public Email(String email) {
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Email is not valid");
        }
    }

   public boolean isValidEmail(String email) {
        String pattern = "^[a-zA-Z0-9._%+_]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,3}$";
        Pattern r = Pattern.compile(pattern);
        return r.matcher(email).matches();
   }
}
