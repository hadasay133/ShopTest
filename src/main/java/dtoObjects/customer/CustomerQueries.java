package dtoObjects.customer;

import java.sql.SQLException;

public class CustomerQueries {


    public CustomerQueries( ) throws SQLException {

    }


    public String getCustomerQuery() {
        return """
                SELECT TOP 1
                    FirstName,
                    LastName,
                    BirthDate,
                    Country,
                    ZipCode,
                    HouseNumber,
                    Street,
                    City,
                    District,
                    Phone,
                    Email,
                    PasswordHash
                FROM Customers
                ORDER BY CustomerID
                """;

    }


}
