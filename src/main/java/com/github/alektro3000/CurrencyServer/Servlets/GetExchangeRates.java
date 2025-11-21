package com.github.alektro3000.CurrencyServer.Servlets;

import com.github.alektro3000.CurrencyServer.Dao.Currency.Currency;
import com.github.alektro3000.CurrencyServer.Dao.Currency.CurrencyDao;
import com.github.alektro3000.CurrencyServer.Dao.DaoException;
import com.github.alektro3000.CurrencyServer.Dao.ExchangeRate.ExchangeRate;
import com.github.alektro3000.CurrencyServer.Dao.ExchangeRate.ExchangeRateDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/exchangeRates")
public class GetExchangeRates extends CurrencyServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try(var writer = resp.getWriter()) {
            var instance = ExchangeRateDao.getInstance();
            var list = instance.getAll().stream().map(ExchangeRate::toString).toList();

            String output = String.join(",", list);

            resp.setContentType("application/json");

            writer.println("[" + output + "]");

            resp.setStatus(200);
        } catch (IOException | DaoException e) {
            writeError(resp, 500, "Internal Server Error");
        }
    }
}
