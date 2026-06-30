package shelter.model;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public sealed abstract class Animal permits Dog, Cat, Bird, ExoticAnimal {

    private final AnimalId id;
    private final String name;
    private final int age;
    private AdoptionStatus status;

    protected Animal(AnimalId id, String name, int age) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.id = (id == null) ? AnimalId.generate() : id;
        this.name = name.trim();
        this.age = age;
        this.status = AdoptionStatus.AVAILABLE;
    }

    protected Animal(String name, int age) {
        this(AnimalId.generate(), name, age);
    }

    public abstract String species();

    public void markAdopted() {
        this.status = AdoptionStatus.ADOPTED;
    }

    public boolean isAvailable() {
        return status == AdoptionStatus.AVAILABLE;
    }
}
