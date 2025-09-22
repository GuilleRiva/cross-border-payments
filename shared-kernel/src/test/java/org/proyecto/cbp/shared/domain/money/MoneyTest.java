package org.proyecto.cbp.shared.domain.money;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Currency;

import static org.assertj.core.api.Assertions.assertThat;


public class MoneyTest {

    @Test
    public void add_twoMoneySameCurrency_shouldReturnSum() {
        Currency ars = Currency.getInstance("ARS");
        Money m1 = new Money(new BigDecimal("10.50"), ars);
        Money m2 = new Money(new BigDecimal("5.25"), ars);

        Money result = m1.add(m2);

        assertThat(result.amount()).isEqualByComparingTo("15.75");
        assertThat(result.currency()).isEqualTo(ars);
    }


    @Test
    public void add_differentCurrency_shouldThrowException() {
        Currency ars = Currency.getInstance("ARS");
        Currency usd = Currency.getInstance("USD");
        Money m1 = new Money(new BigDecimal("10.00"), ars);
        Money m2 = new Money(new BigDecimal("5.00"),usd);

        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> m1.add(m2)
        );
    }
}
