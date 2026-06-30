package shelter.model;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString(callSuper = true)
public non-sealed class ExoticAnimal extends Animal {

    private final String speciesName;

    public ExoticAnimal(String name, int age, String speciesName) {
        super(name, age);
        this.speciesName = (speciesName == null || speciesName.isBlank())
                ? "Exotic" : speciesName.trim();
    }

    @Override
    public String species() {
        return speciesName;
    }
}
