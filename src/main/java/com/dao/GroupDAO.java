package com.dao;
import com.db.DBConnection;
import com.model.Group;
import java.sql.*;
import java.util.*;

public class GroupDAO {
    Connection con = DBConnection.getConnection();

    public boolean groupExists(String name) throws Exception {
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM group1 WHERE group_name=?");
        ps.setString(1, name);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    public void addGroup(String name) throws Exception {
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO group1(group_name) VALUES(?)");
        ps.setString(1, name);
        ps.executeUpdate();
    }

    public List<Group> getAllGroups() throws Exception {
        List<Group> list = new ArrayList<>();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM group1");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Group g = new Group();
            g.setGroupId(rs.getInt("group_id"));
            g.setGroupName(rs.getString("group_name"));
            g.setActive(rs.getBoolean("is_active"));
            list.add(g);
        }
        return list;
    }

    public void updateStatus(int id, boolean status) throws Exception {
        PreparedStatement ps = con.prepareStatement(
            "UPDATE group1 SET is_active=? WHERE group_id=?");
        ps.setBoolean(1, status);
        ps.setInt(2, id);
        ps.executeUpdate();
    }
}