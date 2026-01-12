package dao;

import util.DBConnection;
import java.sql.*;

public class AccountDAO {

    public double getBalance(int accNo) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
                "SELECT balance FROM account WHERE acc_no=?");

        ps.setInt(1, accNo);
        ResultSet rs = ps.executeQuery();

        double balance = 0;
        if (rs.next()) {
            balance = rs.getDouble("balance");
        }
        con.close();
        return balance;
    }

    public void updateBalance(int accNo, double balance)
            throws Exception {

        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
                "UPDATE account SET balance=? WHERE acc_no=?");

        ps.setDouble(1, balance);
        ps.setInt(2, accNo);
        ps.executeUpdate();
        con.close();
    }
}

