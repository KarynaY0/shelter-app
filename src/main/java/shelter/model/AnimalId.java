package shelter.model;

import java.util.UUID;

public final class AnimalId {

    private final UUID value;

    private AnimalId(UUID value) {
        this.value = value;
    }

    public static AnimalId generate() {
        return new AnimalId(UUID.randomUUID());
    }

    public String shortForm() {
        return value.toString().substring(0, 8);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AnimalId other)) return false;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return shortForm();
    }
}
