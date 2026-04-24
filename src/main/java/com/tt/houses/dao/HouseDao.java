package com.tt.houses.dao;

import com.tt.houses.model.House;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HouseDao {

    public List<House> search(String id, String address, String area, String type) throws SQLException {
        DatabaseManager.initialize();

        List<String> conditions = new ArrayList<>();
        List<Object> values = new ArrayList<>();

        if (id != null && !id.isBlank()) {
            conditions.add("LOWER(id) = LOWER(?)");
            values.add(id.trim());
        }
        if (address != null && !address.isBlank()) {
            conditions.add("LOWER(address) LIKE LOWER(?)");
            values.add("%" + address.trim() + "%");
        }
        if (area != null && !area.isBlank()) {
            try {
                int areaValue = Integer.parseInt(area.trim());
                conditions.add("area = ?");
                values.add(areaValue);
            } catch (NumberFormatException ignored) {
                // Bo qua gia tri area khong hop le.
            }
        }
        if (type != null && !type.isBlank()) {
            conditions.add("LOWER(type) = LOWER(?)");
            values.add(type.trim());
        }

        String sql;
        if (conditions.isEmpty()) {
            sql = "SELECT id, address, area, type, sold FROM houses ORDER BY id";
        } else {
            sql = "SELECT id, address, area, type, sold FROM houses WHERE " + String.join(" OR ", conditions)
                    + " ORDER BY id";
        }

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            for (int i = 0; i < values.size(); i++) {
                statement.setObject(i + 1, values.get(i));
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                List<House> houses = new ArrayList<>();
                while (resultSet.next()) {
                    houses.add(new House(
                            resultSet.getString("id"),
                            resultSet.getString("address"),
                            resultSet.getInt("area"),
                            resultSet.getString("type"),
                            resultSet.getInt("sold")));
                }
                return houses;
            }
        }
    }

    public void buy(String id) throws SQLException {
        DatabaseManager.initialize();
        String sql = "UPDATE houses SET sold = 1 WHERE id = ? AND sold = 0";
        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, id);
            statement.executeUpdate();
        }
    }
}
