package com.patua.auth.account.domain;

import java.time.LocalDate;
import java.time.Period;
import java.util.Locale;
import java.util.regex.Pattern;

public final class AccountDocumentValidator {

    private static final Pattern CPF_PATTERN = Pattern.compile("^[0-9]{11}$");
    private static final Pattern CNPJ_PATTERN = Pattern.compile("^[A-Z0-9]{14}$");
    private static final int MINIMUM_ADULT_AGE = 18;

    private AccountDocumentValidator() {
    }

    public static String normalize(String raw) {
        if (raw == null) {
            return "";
        }
        return raw.replaceAll("[^A-Za-z0-9]", "").toUpperCase(Locale.ROOT);
    }

    public static boolean isValidFormat(AccountType type, String rawDocument) {
        String normalized = normalize(rawDocument);
        return switch (type) {
            case PF -> CPF_PATTERN.matcher(normalized).matches();
            case PJ -> CNPJ_PATTERN.matcher(normalized).matches();
        };
    }

    public static boolean isAdult(LocalDate birthDate, LocalDate referenceDate) {
        if (birthDate == null || referenceDate == null) {
            return false;
        }
        return Period.between(birthDate, referenceDate).getYears() >= MINIMUM_ADULT_AGE;
    }
}
