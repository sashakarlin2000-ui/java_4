package fifthPractise;

public class Dog extends Animal {

    private final String breed;

    public Dog(String name, int age, double weight, String breed) {
        super(name, age, weight);
        this.breed = breed;
    }

    @Override
    public String makeSound() {
        return name + " говорит: Гав!";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", breed='" + breed + "'";
    }
}
