package software.ulpgc.katas;

import software.ulpgc.katas.application.Person;
import software.ulpgc.katas.application.PersonStore;
import software.ulpgc.katas.infraestructure.MySqlPersonStore;
import software.ulpgc.katas.infraestructure.RandomPersonStore;
import software.ulpgc.katas.infraestructure.SqlitePersonStore;

import java.io.File;
import java.io.IOException;
import java.sql.*;

public class Main {
    static void main() throws Exception {
        try (PersonStore source = new RandomPersonStore(3);
             PersonStore target = MySqlPersonStore.createWith("//localhost:3306/people", "user", "1234");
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
