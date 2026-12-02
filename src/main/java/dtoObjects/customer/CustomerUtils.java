package dtoObjects.customer;

import java.sql.SQLException;

public class CustomerUtils {
    private final CustomerQueries customerQueries = new CustomerQueries();

    public CustomerUtils() throws SQLException {
    }

//    public CustomerDTO getCustomerFromDB() {
//
//        return DatabaseManager.querySingleObject(
//                customerQueries.getCustomerQuery(),
//                rs -> {
//                    try {
//                        return new CustomerDTO();
//                    } catch (SQLException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//        ).orElseThrow(
//                () -> new RuntimeException("No customer found in database!")
//        );
//    }
}
