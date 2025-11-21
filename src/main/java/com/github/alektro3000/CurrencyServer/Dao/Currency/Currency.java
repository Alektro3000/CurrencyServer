package com.github.alektro3000.CurrencyServer.Dao.Currency;

public class Currency {

    public Currency(String fullname, String code, String sign) {
        this.fullname = fullname;
        this.code = code;
        this.sign = sign;
    }
    public Currency(int id, String fullname, String code, String sign) {
        this.id = id;
        this.fullname = fullname;
        this.code = code;
        this.sign = sign;
    }
    Integer id;
    String fullname;
    String code;
    String sign;

    @Override
    public String toString() {
        return "{" +
               "\"id\":" + id + "," +
               "\"fullname\":\"" + fullname + "\"," +
               "\"code\":\"" + code + "\"," +
               "\"sign\":\"" + sign + "\"" +
               "}";

    }
}
