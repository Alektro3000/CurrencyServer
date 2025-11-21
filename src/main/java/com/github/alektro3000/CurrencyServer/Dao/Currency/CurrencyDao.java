package com.github.alektro3000.CurrencyServer.Dao.Currency;

import com.github.alektro3000.CurrencyServer.ConnectionPool;
import com.github.alektro3000.CurrencyServer.Dao.DaoException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CurrencyDao {
    private static final CurrencyDao instance = new CurrencyDao();
    private static final String DELETE_SQL = "DELETE FROM currencies WHERE id = ?";

    private static final String INSERT_SQL = """
        INSERT INTO currencies (fullname, code, sign) 
        VALUES (?, ?, ?)
        ON CONFLICT (code) DO NOTHING;
        """;

    private static final String UPDATE_SQL = """
    UPDATE currencies SET
    fullname = ?,
    code = ?,
    sign = ?
    where id = ?
    """;
    private static final String FIND_ALL_SQL = """
    SELECT id, fullname, code, sign
        from currencies
    """;
    private static final String FIND_ID_SQL = """
    SELECT id, fullname, code, sign
        from currencies
    where id = ?
    """;
    private static final String FIND_Code_SQL = FIND_ALL_SQL + """
        where code = ?
       """;

    public static CurrencyDao getInstance() {
        return instance;
    }
    public boolean delete(int id) throws DaoException {
        try(var connection = ConnectionPool.getConnection())
        {
            var statement = connection.prepareStatement(DELETE_SQL);
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }
    public Optional<Currency> insert(Currency currency) throws DaoException {
        try(var connection = ConnectionPool.getConnection())
        {
            var statement = connection.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, currency.fullname);
            statement.setString(2, currency.code);
            statement.setString(3, currency.sign);

            statement.executeUpdate();

            var set = statement.getGeneratedKeys();
            if(set.next()) {
                currency.id = set.getInt(1);
                return Optional.of(currency);
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }
    public void update(Currency currency) throws DaoException {
        try(var connection = ConnectionPool.getConnection())
        {
            var statement = connection.prepareStatement(UPDATE_SQL);
            statement.setString(1, currency.fullname);
            statement.setString(2, currency.code);
            statement.setString(3, currency.sign);;
            statement.setInt(4, currency.id);

            statement.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }
    private Currency CurrencyFromCursor(ResultSet set) throws SQLException {
        return new Currency(
                set.getInt("id"),
                set.getString("fullname"),
                set.getString("code"),
                set.getString("sign")
        );
    }
    public Optional<Currency> getById(int id)throws DaoException  {
        try(var connection = ConnectionPool.getConnection())
        {
            var statement = connection.prepareStatement(FIND_ID_SQL);
            statement.setInt(1, id);
            var set = statement.executeQuery();
            if (set.next())
            {
                return Optional.of(CurrencyFromCursor(set));
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }
    public Optional<Currency> getByCode(String code)throws DaoException  {
        try(var connection = ConnectionPool.getConnection())
        {
            var statement = connection.prepareStatement(FIND_Code_SQL);
            statement.setString(1, code);
            var set = statement.executeQuery();
            if (set.next())
            {
                return Optional.of(CurrencyFromCursor(set));
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }
    public List<Currency> getAll() throws DaoException {
        try(var connection = ConnectionPool.getConnection())
        {
            var statement = connection.prepareStatement(FIND_ALL_SQL);
            var set = statement.executeQuery();
            var result = new ArrayList<Currency>();
            while (set.next())
            {
                result.add(CurrencyFromCursor(set));
            }
            return result;
        }catch (SQLException e) {
            throw new DaoException(e);
        }
    }
}
