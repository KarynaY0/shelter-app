package shelter.model;

public final class Bird extends Animal {

    public Bird(String name, int age) {
        super(name, age);
    }

    @Override
    public String species() {
        return "Bird";
    }
}
