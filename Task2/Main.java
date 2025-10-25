import java.util.*;

public class Main {
    public static void main(String[] args) {
        Set<String> countries = new HashSet<>();

        countries.add("Japan");
        countries.add("Canada");
        countries.add("Brazil");
        countries.add("Germany");
        countries.add("Canada"); // duplicate
        countries.add("Australia");

        System.out.println("List of countries (no duplicates):");
        for (String country : countries) {
            System.out.println(country);
        }
    }
}
