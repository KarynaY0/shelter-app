package shelter.model;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString(callSuper = true)
public final class Dog extends Animal {

    private final String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public Dog(AnimalId id, String name, int age, String breed) {
        super(id, name, age);
        this.breed = breed;
    }

    @Override
    public String species() {
        return "Dog";
    }
}
