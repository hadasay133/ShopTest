package dtoObjects;

import sqlConnection.DatabaseManager;

import java.sql.SQLException;

public class CustomerUtils {
    private final CustomerQueries customerQueries = new CustomerQueries();

    public CustomerUtils() throws SQLException {
    }

    public CustomerDTO getCustomerFromDB() {

        return DatabaseManager.querySingleObject(
                customerQueries.getCustomerQuery(),
                rs -> {
                    try {
                        return new CustomerDTO(
                                rs.getString("FirstName"),
                                rs.getString("LastName"),
                                rs.getDate("BirthDate"),
                                rs.getString("Country"),
                                rs.getString("ZipCode"),
                                rs.getString("HouseNumber"),
                                rs.getString("Street"),
                                rs.getString("City"),
                                rs.getString("District"),
                                rs.getString("Phone"),
                                rs.getString("Email"),
                                rs.getString("PasswordHash")

                        );
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                }
        ).orElseThrow(
                () -> new RuntimeException("No customer found in database!")
        );
    }
}
