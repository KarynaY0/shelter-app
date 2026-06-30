package shelter;

import shelter.model.AdoptionRecord;
import shelter.model.Animal;
import shelter.model.Bird;
import shelter.model.Cat;
import shelter.model.Dog;
import shelter.model.ExoticAnimal;
import shelter.model.Rabbit;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private final Shelter<Animal> shelter = new Shelter<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        seed();
        boolean running = true;
        while (running) {
            printMenu();
            switch (readInt("Choose: ")) {
                case 1 -> addAnimal();
                case 2 -> printList("All animals", shelter.listAll());
                case 3 -> searchBySpecies();
                case 4 -> markAdopted();
                case 5 -> printList("Available", shelter.available());
                case 6 -> sortAnimals();
                case 7 -> showStats();
                case 8 -> showHistory();
                case 0 -> running = false;
                default -> System.out.println("Unknown option.");
            }
        }
        System.out.println("Bye!");
    }

    private void seed() {
        shelter.add(new Dog("Rex", 4, "Labrador"));
        shelter.add(new Cat("Luna", 2));
        shelter.add(new Bird("Kiwi", 1));
        shelter.add(new Rabbit("Snowy", 3));
        shelter.add(new ExoticAnimal("Slither", 5, "Snake"));
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1) Add animal");
        System.out.println("2) List all");
        System.out.println("3) Search by species");
        System.out.println("4) Mark adopted");
        System.out.println("5) Show available");
        System.out.println("6) Sort");
        System.out.println("7) Statistics");
        System.out.println("8) Adoption history");
        System.out.println("0) Exit");
    }

    private void addAnimal() {
        System.out.println("1) Dog  2) Cat  3) Bird  4) Rabbit  5) Other");
        int type = readInt("Type: ");
        String name = readText("Name: ");
        int age = readAge("Age: ");
        Animal animal = switch (type) {
            case 1 -> new Dog(name, age, readText("Breed: "));
            case 2 -> new Cat(name, age);
            case 3 -> new Bird(name, age);
            case 4 -> new Rabbit(name, age);
            case 5 -> new ExoticAnimal(name, age, readText("Species: "));
            default -> null;
        };
        if (animal == null) {
            System.out.println("Unknown type.");
            return;
        }
        shelter.add(animal);
        System.out.println("Added " + animal.getName());
    }

    private void searchBySpecies() {
        String species = readText("Species: ");
        printList("Results", shelter.findBySpecies(species));
    }

    private void markAdopted() {
        printList("Available", shelter.available());
        if (shelter.available().isEmpty()) {
            return;
        }
        String id = readText("Animal id: ");
        String adopter = readText("Adopter name: ");
        if (shelter.adopt(id, adopter)) {
            System.out.println("Adopted!");
        } else {
            System.out.println("Could not adopt that animal.");
        }
    }

    private void sortAnimals() {
        System.out.println("1) By name  2) By age");
        List<Animal> sorted = switch (readInt("Choose: ")) {
            case 1 -> shelter.sortedByName();
            case 2 -> shelter.sortedByAge();
            default -> List.of();
        };
        printList("Sorted", sorted);
    }

    private void showStats() {
        System.out.println("Total: " + shelter.size());
        System.out.printf("Average age: %.1f%n", shelter.averageAge());
        shelter.oldest().ifPresent(a -> System.out.println("Oldest: " + a.getName()));
        for (Map.Entry<String, Long> e : shelter.countBySpecies().entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }
    }

    private void showHistory() {
        List<AdoptionRecord> history = shelter.adoptionHistory();
        if (history.isEmpty()) {
            System.out.println("No adoptions yet.");
            return;
        }
        for (AdoptionRecord r : history) {
            System.out.println(r.getAdoptionDate() + "  " + r.getAnimalName()
                    + " (" + r.getSpecies() + ") -> " + r.getAdopterName());
        }
    }

    private void printList(String title, List<Animal> animals) {
        System.out.println("--- " + title + " ---");
        if (animals.isEmpty()) {
            System.out.println("(none)");
            return;
        }
        for (Animal a : animals) {
            System.out.println(a.getId().shortForm() + "  " + a.species() + "  "
                    + a.getName() + "  age " + a.getAge() + "  "
                    + (a.isAvailable() ? "available" : "adopted"));
        }
    }

    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();
            if (value != null && !value.isBlank()) {
                return value.trim();
            }
            System.out.println("Value cannot be empty.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a number.");
            }
        }
    }

    private int readAge(String prompt) {
        while (true) {
            int age = readInt(prompt);
            if (age >= 0) {
                return age;
            }
            System.out.println("Age cannot be negative.");
        }
    }
}
