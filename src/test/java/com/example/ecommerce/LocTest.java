package com.example.ecommerce;

import com.example.ecommerce.entities.Category;
import com.example.ecommerce.utils.CpfUtil;
import com.example.ecommerce.utils.DateUtil;
import com.example.ecommerce.utils.EmailUtil;
import com.example.ecommerce.utils.PriceUtil;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class LocTest {

    // Equivalente: @Check(validation = "check-expect %s 1", mockValues = "{ \"id\": 1 }")
    @Test
    void shouldReturnIdWhenIdIsOne() {
        Category category = new Category(1L, "");

        assertEquals(1L, category.getId());
    }

    // Equivalente: @Check(validation = "check-effect id 1", args = { "1" })
    @Test
    void shouldUpdateIdWhenValueIsOne() {
        Category category = new Category();
        category.setId(1L);

        assertEquals(1L, category.getId());
    }

    // Equivalente: @Check(validation = "check-expect %s 'name'", mockValues = "{ \"name\": \"name\" }")
    @Test
    void shouldReturnNameWhenNameIsSet() {
        Category category = new Category(1L, "name");

        assertEquals("name", category.getName());
    }

    // Equivalente: @Check(validation = "check-effect name 'category'", args = { "category" })
    @Test
    void shouldSetNameWhenCategoryIsGiven() {
        Category category = new Category();

        category.setName("category");

        assertEquals("category", category.getName());
    }

    // Equivalente: @Check(validation = "check-expect %s '2025-08-20T14:30:00Z'", args = {"2025-08-05T14:30:00Z", "15"})
    @Test
    void shouldReturnInstantPlus15Days() {
        Instant baseDate = Instant.parse("2025-08-05T14:30:00Z");

        Instant result = DateUtil.addDaysToInstant(baseDate, 15);

        assertEquals(Instant.parse("2025-08-20T14:30:00Z"), result);
    }

    // Equivalente: @Check(validation = "check-expect %s true", args = {"user@gmail.com"})
    // Equivalente: @Check(validation = "check-expect %s false", args = {"user@gmail"})
    @Test
    void shouldValidateEmailCorrectly() {
        boolean resultForCorrectEmail = EmailUtil.isValidEmail("user@gmail.com");
        assertTrue(resultForCorrectEmail);
        boolean resultForInCorrectEmail = EmailUtil.isValidEmail("user@gmail");
        assertFalse(resultForInCorrectEmail);
    }

    // Equivalente: @Check(validation = "check-expect %s 59.97", args = {"19.99", "3"})
    @Test
    void shouldCalculateTotalCorrectly() {
        BigDecimal unitPrice = new BigDecimal("19.99");

        BigDecimal result = PriceUtil.calculateTotal(unitPrice, 3);

        assertEquals(new BigDecimal("59.97"), result);
    }

    // Equivalente: @Check(validation = "check-expect %s '***.***.789-01'", args = {"123.456.789-01"})
    @Test
    void shouldMaskCpfCorrectly() {
        String result = CpfUtil.maskCPF("123.456.789-01");
        assertEquals("***.***.789-01", result);
    }

    // Equivalente: @Check(validation = "check-expect %s true", args = {"19.99"})
    // Equivalente: @Check(validation = "check-expect %s false", args = {"-19.99"})
    // Equivalente: @Check(validation = "check-expect %s true", args = {"0"})
    @Test
    void shouldValidatePriceCorrectly() {
        boolean resultPositive = PriceUtil.isValidPrice(new BigDecimal("19.99"));
        assertTrue(resultPositive);
        boolean resultNegative = PriceUtil.isValidPrice(new BigDecimal("-19.99"));
        assertFalse(resultNegative);
        boolean resultZero = PriceUtil.isValidPrice(BigDecimal.ZERO);
        assertTrue(resultZero);
    }

    // Equivalente: @Check(validation = "check-expect %s 'R$ 9,00'", args = {"9.00"})
    @Test
    void shouldReturnFormattedPriceWhenValueIsNine() {
        String result = PriceUtil.formatPrice(new BigDecimal("9.00"));
        result = result.replace('\u00A0', ' ');
        assertEquals("R$ 9,00", result);
    }

}
