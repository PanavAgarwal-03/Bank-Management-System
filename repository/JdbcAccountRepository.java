package repository;

import config.DBConfig;
import model.*;

import java.sql.*;

public class JdbcAccountRepository implements AccountRepository {

    @Override
    public void save(Account acc) {
        String sql = "INSERT INTO accounts VALUES (?, ?, ?, ?)";

        try (Connection con = DBConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, acc.getAccountNumber());
            ps.setString(2, acc.getHolderName());
            ps.setDouble(3, acc.getBalance());
            ps.setString(4, acc.getAccountType());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Account findByAccountNo(int accNo) {
        String sql = "SELECT * FROM accounts WHERE account_no=?";

        try (Connection con = DBConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) return null;

            String type = rs.getString("account_type");

            Account acc = type.equals("SAVINGS")
                ? new SavingsAccount(accNo, rs.getString("holder_name"), rs.getDouble("balance"))
                : new CurrentAccount(accNo, rs.getString("holder_name"), rs.getDouble("balance"));

            return acc;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Account acc) {
        String sql = "UPDATE accounts SET balance=? WHERE account_no=?";

        try (Connection con = DBConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, acc.getBalance());
            ps.setInt(2, acc.getAccountNumber());
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
