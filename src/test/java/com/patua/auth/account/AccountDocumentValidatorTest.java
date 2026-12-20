package com.patua.auth.account;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.patua.auth.account.domain.AccountDocumentValidator;
import com.patua.auth.account.domain.AccountType;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class AccountDocumentValidatorTest {

    @Test
    void validatesCpfAndAlphanumericCnpjFormats() {
        assertTrue(AccountDocumentValidator.isValidFormat(AccountType.PF, "123.456.789-01"));
        assertFalse(AccountDocumentValidator.isValidFormat(AccountType.PF, "12345"));
        assertTrue(AccountDocumentValidator.isValidFormat(AccountType.PJ, "12.ABC.345/01DE-35"));
        assertFalse(AccountDocumentValidator.isValidFormat(AccountType.PJ, "12345678901"));
    }

    @Test
    void enforcesAdultMinimumAge() {
        LocalDate today = LocalDate.of(2026, 12, 20);
        assertTrue(AccountDocumentValidator.isAdult(LocalDate.of(2008, 12, 20), today));
        assertFalse(AccountDocumentValidator.isAdult(LocalDate.of(2008, 12, 21), today));
    }
}
