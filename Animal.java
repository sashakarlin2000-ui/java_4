package fifthPractise;

public abstract class Animal implements Comparable<Animal> {
    protected String name;
    protected int age;
    protected double weight;

    public Animal(String name, int age, double weight){
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    public abstract String makeSound();

    @Override
    public int compareTo(Animal other){
        return Double.compare(this.weight, other.weight);
    }

    @Override
    public String toString(){
        return  getClass().getSimpleName() + " " +
                "name = " + name + " " +
                "age = " + age + " "+
                " weight = " + weight + " kg";
    }
}
