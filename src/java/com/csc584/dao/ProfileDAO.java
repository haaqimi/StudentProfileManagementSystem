package com.csc584.dao;

import com.csc584.model.ProfileBean;
import com.csc584.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** All JDBC operations on the Profile table. */
public class ProfileDAO {

    private ProfileBean map(ResultSet rs) throws SQLException {
        return new ProfileBean(
                rs.getString("studentID"),
                rs.getString("name"),
                rs.getString("programme"),
                rs.getString("email"),
                rs.getString("hobbies"),
                rs.getString("introduction"));
    }

    /** INSERT */
    public void insert(ProfileBean p) throws SQLException {
        String sql = "INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getStudentID());
            ps.setString(2, p.getName());
            ps.setString(3, p.getProgramme());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntroduction());
            ps.executeUpdate();
        }
    }

    /** SELECT one record */
    public ProfileBean findById(String id) throws SQLException {
        String sql = "SELECT * FROM Profile WHERE studentID = ?";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public boolean exists(String id) throws SQLException {
        return findById(id) != null;
    }

    /** SELECT all records (no filter) */
    public List<ProfileBean> findAll() throws SQLException {
        return search(null, null, null);
    }

    /**
     * SELECT with optional search / filter.
     * keyword   : matches Student ID or Name (partial, case-insensitive)
     * programme : exact programme filter
     * hobby     : partial match inside hobbies
     */
    public List<ProfileBean> search(String keyword, String programme, String hobby) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM Profile WHERE 1=1");
        List<String> params = new ArrayList<String>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (LOWER(studentID) LIKE ? OR LOWER(name) LIKE ?)");
            String k = "%" + keyword.trim().toLowerCase() + "%";
            params.add(k);
            params.add(k);
        }
        if (programme != null && !programme.trim().isEmpty()) {
            sql.append(" AND programme = ?");
            params.add(programme.trim());
        }
        if (hobby != null && !hobby.trim().isEmpty()) {
            sql.append(" AND LOWER(hobbies) LIKE ?");
            params.add("%" + hobby.trim().toLowerCase() + "%");
        }
        sql.append(" ORDER BY name");

        List<ProfileBean> list = new ArrayList<ProfileBean>();
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        }
        return list;
    }

    /** Distinct programmes - used to fill the filter drop-down. */
    public List<String> getProgrammes() throws SQLException {
        List<String> list = new ArrayList<String>();
        String sql = "SELECT DISTINCT programme FROM Profile ORDER BY programme";
        try (Connection con = DBUtil.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(rs.getString(1));
            }
        }
        return list;
    }

    /** UPDATE (studentID is the key and is not changed) */
    public boolean update(ProfileBean p) throws SQLException {
        String sql = "UPDATE Profile SET name = ?, programme = ?, email = ?, hobbies = ?, "
                + "introduction = ? WHERE studentID = ?";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getProgramme());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getHobbies());
            ps.setString(5, p.getIntroduction());
            ps.setString(6, p.getStudentID());
            return ps.executeUpdate() > 0;
        }
    }

    /** DELETE */
    public boolean delete(String id) throws SQLException {
        String sql = "DELETE FROM Profile WHERE studentID = ?";
        try (Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
