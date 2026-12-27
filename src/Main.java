import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> persons = new ArrayList<>();
        persons.add(new Employee("John", "Lennon", "Manager", 27045.78));
        persons.add(new Employee("George", "Harrison", "Developer", 50000.00));
        persons.add(new Student("Ringo", "Starr", 2.50));
        persons.add(new Student("Paul", "McCartney", 3.85));

        Collections.sort(persons);
        printData(persons);
    }

    public static void printData(Iterable<Person> persons) {
        for (Person p : persons) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", p.toString(), p.getPaymentAmount());
        }
    }
}
