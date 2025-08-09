import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws Exception {List<String> names = Arrays.asList("Jack", "Connor", "Harry", "George", "Samuel", "John");
        List<String> families = Arrays.asList("Evans", "Young", "Harris", "Wilson", "Davies", "Adamson", "Brown");
        Collection<Person> population = new ArrayList<>();
        for (int i = 0; i < 10_000_000; i++) {
            population.add(new Person(
                        names.get(new Random().nextInt(names.size())),
                        families.get(new Random().nextInt(families.size())),
                        new Random().nextInt(100),
                        Sex.values()[new Random().nextInt(Sex.values().length)],
                        Education.values()[new Random().nextInt(Education.values().length)])
            );
        }

        // Пункт 1.
        long childrenNumber = population.stream()
                .filter(p -> p.getAge() < 18)
                .count();

        // Пункт 2.
        List<String> soldiers = population.stream()
                .filter(p -> p.getAge() >= 18 && p.getAge() <= 27 && p.getSex() == Sex.MAN)
                .map(p -> p.getFamily())
                .toList();

        // Пункт 3.
        List<Person> potentialEmployees = population.stream()
            .filter(p -> p.getEducation() == Education.HIGHER && p.getAge() >= 18 && p.getAge() <= (p.getSex() == Sex.MAN ? 65 : 60))
            .sorted((a, b) -> a.getFamily().compareTo(b.getFamily()))
            .toList();
    }
}
