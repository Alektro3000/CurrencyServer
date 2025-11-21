package com.github.alektro3000.CurrencyServer.Dao.ExchangeRate;

import com.github.alektro3000.CurrencyServer.Dao.Currency.Currency;

import java.math.BigDecimal;

public class ExchangeRate {

    public ExchangeRate(Currency baseCurrency,
                        Currency targetCurrency,
                        BigDecimal rate) {
        this(null, baseCurrency, targetCurrency, rate);
    }
    public ExchangeRate(Integer id,
                        Currency baseCurrency,
                        Currency targetCurrency,
                        BigDecimal rate) {
        this.id = id;
        this.baseCurrency = baseCurrency;
        this.targetCurrency = targetCurrency;
        this.rate = rate;
    }
    Integer id;
    Currency baseCurrency;
    Currency targetCurrency;
    BigDecimal rate;

    @Override
    public String toString() {
        return "{" +
               "\"id\":" + id + "," +
               "\"baseCurrency\":\"" + baseCurrency + "\"," +
               "\"targetCurrency\":\"" + targetCurrency + "\"," +
               "\"rate\":\"" + rate + "\"" +
               "}";

    }
}
