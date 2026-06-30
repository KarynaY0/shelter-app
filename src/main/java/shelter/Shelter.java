package shelter;

import shelter.model.AdoptionRecord;
import shelter.model.Animal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Shelter<T extends Animal> {

    private final List<T> animals = new ArrayList<>();
    private final List<AdoptionRecord> history = new ArrayList<>();

    public void add(T animal) {
        animals.add(animal);
    }

    public List<T> listAll() {
        return animals;
    }

    public List<T> findBySpecies(String species) {
        return CollectionUtils.filter(animals,
                a -> a.species().equalsIgnoreCase(species.trim()));
    }

    public List<T> available() {
        return CollectionUtils.filter(animals, Animal::isAvailable);
    }

    public Optional<T> findById(String shortId) {
        return CollectionUtils.filter(animals,
                a -> a.getId().shortForm().equalsIgnoreCase(shortId.trim()))
                .stream().findFirst();
    }

    public boolean adopt(String shortId, String adopterName) {
        Optional<T> found = findById(shortId);
        if (found.isEmpty() || !found.get().isAvailable()) {
            return false;
        }
        T animal = found.get();
        animal.markAdopted();
        history.add(new AdoptionRecord(animal.getName(), animal.species(),
                adopterName, LocalDate.now()));
        return true;
    }

    public List<T> sortedByName() {
        return CollectionUtils.sortedBy(animals,
                Comparator.comparing(Animal::getName, String.CASE_INSENSITIVE_ORDER));
    }

    public List<T> sortedByAge() {
        return CollectionUtils.sortedBy(animals, Comparator.comparingInt(Animal::getAge));
    }

    public double averageAge() {
        return CollectionUtils.average(animals, Animal::getAge);
    }

    public Optional<T> oldest() {
        return CollectionUtils.max(animals, Comparator.comparingInt(Animal::getAge));
    }

    public Map<String, Long> countBySpecies() {
        return CollectionUtils.countBy(animals, Animal::species);
    }

    public List<AdoptionRecord> adoptionHistory() {
        return history;
    }

    public int size() {
        return animals.size();
    }
}
