package fifthPractise;

public class Cat extends Animal{

    private final String breed;

    public Cat(String name, int age, double weight, String breed) {
        super(name, age, weight);
        this.breed = breed;
    }

    @Override
    public String makeSound() {
        return "Кошка" + name + "мяукает";
    }

    @Override
    public String toString(){
        return super.toString() +
                "breed = " + breed;
    }

}
