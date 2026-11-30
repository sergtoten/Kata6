package software.ulpgc.katas.infraestructure;

import software.ulpgc.katas.application.Person;
import software.ulpgc.katas.application.PersonStore;

import java.io.File;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqlitePersonStore implements PersonStore {

    private final Connection connection;
    private final PreparedStatement statement;

    private static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS people (id INT PRIMARY KEY, name VARCHAR(255))";
    private static final String ADD_PERSON = "INSERT INTO people (id, name) VALUES (?, ?) ON CONFLICT (id) DO UPDATE SET name = excluded.name";
    private static final String SELECT_ALL_PERSON = "SELECT * FROM people";

    private SqlitePersonStore(File file) throws SQLException {
        connection = DriverManager.getConnection("jdbc:sqlite:" + file.getAbsolutePath());
        connection.createStatement().execute(CREATE_TABLE);
        statement = connection.prepareStatement(ADD_PERSON);
    }

    public static SqlitePersonStore createWith(File file) throws SQLException {
        return new SqlitePersonStore(file);
    }

    @Override
    public List<Person> loadAll() throws Exception {
        ResultSet resultSet = connection.createStatement().executeQuery(SELECT_ALL_PERSON);
        List<Person> people = new ArrayList<>();
        while (resultSet.next()) {
            people.add(toPerson(resultSet));
        }
        return people;
    }

    private Person toPerson(ResultSet resultSet) throws SQLException {
        return new Person(
                resultSet.getInt("id"),
                resultSet.getString("name")
        );
    }

    @Override
    public void add(Person person) throws Exception {
        try {
            statement.setInt(1, person.id());
            statement.setString(2, person.name());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws IOException {
        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
