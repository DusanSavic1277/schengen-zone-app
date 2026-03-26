package schengenapp.v3.service;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import schengenapp.v3.model.Person;
import java.util.ArrayList;
import java.util.List;

public class DataService {

    private static final String DATA_FILE = "data.dat";

    public List<Person> loadPeople() {

        try (
                ObjectInputStream in = new ObjectInputStream(new FileInputStream(DATA_FILE))) {

            return (List<Person>) in.readObject();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public void savePeople(List<Person> people) {

        try (
                ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {

            out.writeObject(people);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}