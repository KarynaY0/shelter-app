package shelter.model;

import lombok.Value;

import java.time.LocalDate;

@Value
public class AdoptionRecord {
    String animalName;
    String species;
    String adopterName;
    LocalDate adoptionDate;
}
