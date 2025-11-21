package com.github.alektro3000.CurrencyServer.Dao.ExchangeRate;

import com.github.alektro3000.CurrencyServer.ConnectionPool;
import com.github.alektro3000.CurrencyServer.Dao.Currency.Currency;
import com.github.alektro3000.CurrencyServer.Dao.DaoException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExchangeRateDao {
    private static ExchangeRateDao exchangeRate = new ExchangeRateDao();
    public static ExchangeRateDao getInstance() {
        return exchangeRate;
    }

    private static final String FIND_ALL_SQL = """
    SELECT e.id,
           b.id,
           b.code,
           b.fullname,
           b.sign,
           t.id,
           t.code,
           t.fullname,
           t.sign,
           e.rate
        from exchange_rates as e
    join currencies as b on base_currency = b.id
    join currencies as t on target_currency = t.id
    """;
    private static final String FIND_BY_ID_SQL = FIND_ALL_SQL + """
            where e.id = ?;
            """;
    private static final String FIND_BY_CODE_SQL = FIND_ALL_SQL + """
            where b.code = ? and b.code = ?;
            """;

    private Currency CurrencyFromCursor(ResultSet set, String prefix) throws SQLException {
        return new Currency(
                set.getInt(prefix+"id"),
                set.getString(prefix+"fullname"),
                set.getString(prefix+"code"),
                set.getString(prefix+"sign")
        );
    }
    ExchangeRate ExchangeRateFromCursor(ResultSet set) throws SQLException {
        return new ExchangeRate(
                set.getInt("id"),
                CurrencyFromCursor(set,"b."),
                CurrencyFromCursor(set, "t."),
                set.getBigDecimal("rate"));
    }


    public List<ExchangeRate> getAll() throws DaoException {
        try(var connection = ConnectionPool.getConnection())
        {
            var statement = connection.prepareStatement(FIND_ALL_SQL);
            var set = statement.executeQuery();
            var result = new ArrayList<ExchangeRate>();
            while (set.next())
            {
                result.add(ExchangeRateFromCursor(set));
            }
            return result;
        }catch (SQLException e) {
            throw new DaoException(e);
        }
    }

    public Optional<ExchangeRate> getByCode(String codeA, String codeB)throws DaoException  {
        try(var connection = ConnectionPool.getConnection())
        {
            var statement = connection.prepareStatement(FIND_BY_CODE_SQL);
            statement.setString(1, codeA);
            statement.setString(2, codeB);
            var set = statement.executeQuery();
            if (set.next())
            {
                return Optional.of(ExchangeRateFromCursor(set));
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }
    public Optional<ExchangeRate> getById(int id) throws DaoException  {
        try(var connection = ConnectionPool.getConnection())
        {
            var statement = connection.prepareStatement(FIND_BY_ID_SQL);
            statement.setInt(1, id);
            var set = statement.executeQuery();
            if (set.next())
            {
                return Optional.of(ExchangeRateFromCursor(set));
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }
}
