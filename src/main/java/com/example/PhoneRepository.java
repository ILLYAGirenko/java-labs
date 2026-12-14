package com.example;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Properties;

/**
 * Saves phones to the database.
 */
public class PhoneRepository {
    private static final String INSERT_SQL = """
            INSERT INTO phones (type, brand, model, memory, price, color, year,
                                os, button_count, refresh_rate, ip_rating)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

    private String url;
    private String user;
    private String password;

    /**
     * Reads connection parameters from the config file.
     *
     * @param configPath path to the config file
     * @throws IOException              if the file cannot be read
     * @throws IllegalArgumentException if a parameter is missing
     */
    public PhoneRepository(String configPath) throws IOException {
        Properties properties = new Properties();
        try (FileReader reader = new FileReader(configPath, StandardCharsets.UTF_8)) {
            properties.load(reader);
        }
        url = getRequired(properties, "db.url");
        user = getRequired(properties, "db.user");
        password = getRequired(properties, "db.password");
    }

    /**
     * Inserts the phone into the table.
     * If the database is not available or the query fails, prints an error.
     *
     * @param phone phone to save
     * @return true if the phone was saved
     */
    public boolean save(Phone phone) {
        boolean saved = false;
        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL)) {
            fillStatement(statement, phone);
            statement.executeUpdate();
            saved = true;
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return saved;
    }

    /** Returns the value of the key, throws IllegalArgumentException if it is missing. */
    private String getRequired(Properties properties, String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Missing config parameter: " + key);
        }
        return value;
    }

    /**
     * Puts the phone fields into the query parameters.
     * Fields that the type does not have are set to NULL.
     *
     * @param statement prepared insert query
     * @param phone     phone to save
     * @throws SQLException if a parameter cannot be set
     */
    private void fillStatement(PreparedStatement statement, Phone phone) throws SQLException {
        statement.setString(1, phone.getClass().getSimpleName());
        statement.setString(2, phone.getBrand());
        statement.setString(3, phone.getModel());
        statement.setInt(4, phone.getMemory());
        statement.setDouble(5, phone.getPrice());
        statement.setString(6, phone.getColor().name());
        statement.setInt(7, phone.getYear());

        if (phone instanceof SmartPhone) {
            statement.setString(8, ((SmartPhone) phone).getOs());
        } else {
            statement.setNull(8, Types.VARCHAR);
        }
        if (phone instanceof KeypadPhone) {
            statement.setInt(9, ((KeypadPhone) phone).getButtonCount());
        } else {
            statement.setNull(9, Types.INTEGER);
        }
        if (phone instanceof GamingPhone) {
            statement.setInt(10, ((GamingPhone) phone).getRefreshRate());
        } else {
            statement.setNull(10, Types.INTEGER);
        }
        if (phone instanceof RuggedPhone) {
            statement.setString(11, ((RuggedPhone) phone).getIpRating());
        } else {
            statement.setNull(11, Types.VARCHAR);
        }
    }
}