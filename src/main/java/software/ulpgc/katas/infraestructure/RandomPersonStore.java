package software.ulpgc.katas.infraestructure;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import software.ulpgc.katas.application.Person;
import software.ulpgc.katas.application.PersonStore;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class RandomPersonStore implements PersonStore {
    private final int count;

    public RandomPersonStore(int count) {
        this.count = count;
    }

    @Override
    public List<Person> loadAll() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create("https://randomuser.me/api/?results=" + count)).build();
        String response = client.send(request, HttpResponse.BodyHandlers.ofString()).body();
        JsonArray results = JsonParser.parseString(response).getAsJsonObject().getAsJsonArray("results");

        List<Person> people = new ArrayList<>();
        int id = 1;
        for (JsonElement element : results) {
            JsonObject name = element.getAsJsonObject().getAsJsonObject("name");
            people.add(new Person(id++, name.get("first").getAsString() + " " + name.get("last").getAsString()));
        }
        return people;
    }

    @Override
    public void add(Person person) {
        throw new UnsupportedOperationException("La API es solo de lectura");
    }

    @Override
    public void close() {}
}
