package software.ulpgc.katas.application;

import java.io.Closeable;
import java.util.List;

public interface PersonStore extends Closeable {
    List<Person> loadAll() throws Exception;
    void add (Person person) throws Exception;

}
