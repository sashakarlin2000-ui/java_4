package fifthPractise;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Animal[] animals = {
                new Dog("Бобик", 3, 12.5, "Овчарка"),
                new Cat("Барсик", 2, 4.2, "Британская"),
                new Dog("Рекс", 5, 25.0, "Доберман"),
                new Cat("Мурка", 4, 3.8, "Сиамская")
        };

        System.out.println("Все животные");

        for (Animal animal : animals) {
            System.out.println(animal);
            animal.makeSound();
        }

        Arrays.sort(animals);

        System.out.println("После сортировки (по весу)");

        for (Animal animal : animals) {
            System.out.println(animal);
        }
    }
}