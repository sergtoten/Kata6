package software.ulpgc.katas;

import software.ulpgc.katas.application.Person;
import software.ulpgc.katas.application.PersonStore;
import software.ulpgc.katas.infraestructure.RandomPersonStore;
import software.ulpgc.katas.infraestructure.SqlitePersonStore;

import java.io.File;
import java.io.IOException;
import java.sql.*;

public class Main {
    static void main() throws Exception {
        try (PersonStore source = new RandomPersonStore(3);
             PersonStore target = SqlitePersonStore.createWith(new File("db/sqlite/people.db"));
        ) {
            for (Person person : source.loadAll()) {
                target.add(person);
            }
            for (Person person : target.loadAll()) {
                System.out.println(person);
            }
        }
    }
}
