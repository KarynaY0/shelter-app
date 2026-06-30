package shelter.model;

public final class Cat extends Animal {

    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public String species() {
        return "Cat";
    }
}
