package software.ulpgc.katas;

import software.ulpgc.katas.application.Person;

import java.sql.*;

public class Main {
    static void main() throws SQLException {
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:db/sqlite/people.db");
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM people");) {
            while (resultSet.next()) {
                System.out.println(toPerson(resultSet));
            }
        }
    }

    private static Person toPerson(ResultSet resultSet) throws SQLException {
        return new Person(
                resultSet.getInt("id"),
                resultSet.getString("name")
        );
    }
}
