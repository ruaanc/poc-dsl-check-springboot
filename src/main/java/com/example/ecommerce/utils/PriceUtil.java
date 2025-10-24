package com.example.ecommerce.utils;

import com.example.ecommerce.annotation.Check;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class PriceUtil {

    private PriceUtil() {}

    /**
     * Calculates the total price by multiplying the unit price by the quantity.
     *
     * @param unitPrice the price per single unit; must be non-null and non-negative
     * @param quantity  the number of units; must be zero or positive
     * @return the total price as a {@link BigDecimal} representing unitPrice * quantity
     * @throws IllegalArgumentException if unitPrice is null or negative, or if quantity is negative
     */
    @Check(validation = "check-expect %s 59.97", args = {"19.99", "3"})
//    @Check(validation = "check-expect %s 59.97", args = {"19.99", "4"})
    public static BigDecimal calculateTotal(BigDecimal unitPrice, int quantity) {
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Unit price invalid.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity invalid.");
        }

        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    /**
     * Validates a price to ensure it's non-null and non-negative.
     *
     * @param price the price to validate
     * @return true if valid, false otherwise
     */
    @Check(validation = "check-expect %s true", args = {"19.99"})
    @Check(validation = "check-expect %s false", args = {"-19.99"})
    @Check(validation = "check-expect %s true", args = {"0"})
//    @Check(validation = "check-expect %s true", args = {"-1"})
    public static boolean isValidPrice(BigDecimal price) {
        return price != null && price.compareTo(BigDecimal.ZERO) >= 0;
    }

    /**
     * Formats a price in Brazilian Real (R$).
     *
     * @param price the price as BigDecimal
     * @return the formatted price string (e.g., R$ 1.234,56)
     */
    @Check(validation = "check-expect %s 'R$ 9,00'", args = {"9.00"})
//    @Check(validation = "check-expect %s '$ 9,00'", args = {"9.00"})
    public static String formatPrice(BigDecimal price) {
        if (price == null) return null;

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return format.format(price);
    }

    /**
     * Masks the price to hide the full value.
     * Example: R$ 1.234,56 → R$ ****,56
     *
     * @param price the price as BigDecimal
     * @return a masked string with cents visible
     */
    @Check(validation = "check-expect %s 'R$ ****.00'", args = {"9.00"})
    public static String maskPrice(BigDecimal price) {
        if (price == null) return null;

        BigDecimal cents = price.remainder(BigDecimal.ONE).setScale(2, BigDecimal.ROUND_HALF_EVEN);
        return "R$ ****" + cents.toString().substring(1);
    }

}
