package practise6;

public enum Planet {

    EARTH("Земля", 9.81),
    MOON("Луна", 1.62),
    MARS("Марс", 3.71),
    JUPITER("Юпитер", 24.79),
    VENUS("Венера", 8.87);

    private final String title;
    private final double gravity;

    Planet(String title, double gravity) {
        this.title = title;
        this.gravity = gravity;
    }

    public String getTitle() {
        return title;
    }

    public double getGravity() {
        return gravity;
    }

    public static Planet fromTitle(String title) {
        for (Planet p : values()) {
            if (p.title.equalsIgnoreCase(title.trim())) {
                return p;
            }
        }
        throw new IllegalArgumentException("Неизвестная планета: " + title);
    }
}