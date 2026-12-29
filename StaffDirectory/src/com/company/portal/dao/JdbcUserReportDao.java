package com.company.portal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.stereotype.Repository;

import com.company.portal.model.Gender;
import com.company.portal.model.User;

/** Plain JDBC data access, used by the Database page. Never reads password hashes. */
@Repository
public class JdbcUserReportDao implements UserReportDao {

    private static final String SELECT_ALL =
            "SELECT id, name, date_of_birth, gender, address, city, state, login_id, created_at "
          + "FROM employees ORDER BY id";

    @Autowired
    private DataSource dataSource;

    @Override
    public List<User> readTable() {
        List<User> rows = new ArrayList<User>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getLong("id"));
                u.setName(rs.getString("name"));
                u.setDateOfBirth(rs.getDate("date_of_birth"));
                u.setGender(Gender.valueOf(rs.getString("gender")));
                u.setAddress(rs.getString("address"));
                u.setCity(rs.getString("city"));
                u.setState(rs.getString("state"));
                u.setLoginId(rs.getString("login_id"));
                u.setCreatedAt(rs.getTimestamp("created_at"));
                rows.add(u);
            }
        } catch (SQLException e) {
            throw new DataAccessResourceFailureException("Could not read the employees table", e);
        }
        return rows;
    }
}
