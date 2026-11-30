package practise6;

public record GravityResult(String description, double mass, Planet planet,
                            double weight) implements Comparable<GravityResult> {

    @Override
    public int compareTo(GravityResult other) {
        return Double.compare(this.weight, other.weight); // сортировка по весу
    }

    @Override
    public String toString() {
        return String.format("%s: масса %.2f кг, планета %s, вес %.2f Н",
                description, mass, planet.getTitle(), weight);
    }
}