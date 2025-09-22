package org.proyecto.cbp.shared.domain.money;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public record Money(BigDecimal amount, Currency currency) {
    public Money {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(currency);
    }

    public Money add(Money other) { requireSameCurrency(other); return  new Money(amount.add(other.amount), currency);}
    public Money subtract(Money other) {requireSameCurrency(other); return new Money(amount.subtract(other.amount), currency);}
    public Money multiply(BigDecimal factor, RoundingPolicy policy) {
        return new Money(policy.scale(amount.multiply(factor)), currency);
    }

    private void requireSameCurrency(Money other) {
        if (!currency.equals(other.currency)) throw new IllegalArgumentException("Currency mismatch: %s vs %s" .formatted(currency, other.currency));
    }

    public static Money of(BigDecimal amount, Currency currency, RoundingPolicy policy) {
        return new Money(policy.scale(amount), currency);
    }

    public enum RoundingPolicy{
        SCALE_9_HALF_UP(9, RoundingMode.HALF_UP);
        private final int scale; private final RoundingMode mode;
        RoundingPolicy(int s, RoundingMode m) {this.scale = s; this.mode= m;}
        public BigDecimal scale(BigDecimal v) {return v.setScale(scale,mode);}
    }

    public record CurrencyPair(Currency base, Currency quote) {
        public CurrencyPair { if (base.equals(quote)) throw new IllegalArgumentException("base ==quote");}
    }

    public record ExchangeRate(CurrencyPair pair, BigDecimal rate, java.time.Instant at) {
        public ExchangeRate { if(rate.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("rate must be > 0");}
        public Money convert(Money from, RoundingPolicy policy) {
            if (!from.currency().equals(pair.base)) throw new IllegalArgumentException("Money currency != pair.base");
            return new Money(policy.scale(from.amount().multiply(rate)), pair.quote);
        }

    }
}
