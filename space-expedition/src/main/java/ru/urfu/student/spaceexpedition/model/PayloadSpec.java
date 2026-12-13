package ru.urfu.student.spaceexpedition.model;

public record PayloadSpec(String name, double massKg, int priorityLevel)
        implements Comparable<PayloadSpec> {

    public PayloadSpec {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название груза не может быть пустым");
        }
        if (massKg <= 0) {
            throw new IllegalArgumentException("Масса груза должна быть больше 0");
        }
        if (priorityLevel < 1 || priorityLevel > 5) {
            throw new IllegalArgumentException("Приоритет груза должен быть в диапазоне от 1 до 5");
        }
    }

    @Override
    public int compareTo(PayloadSpec other) {
        int byPriority = Integer.compare(this.priorityLevel, other.priorityLevel);
        if (byPriority != 0) {
            return byPriority;
        }
        return Double.compare(this.massKg, other.massKg);
    }

    public PayloadSpec withUpdatedMass(double newMassKg) {
        return new PayloadSpec(this.name, newMassKg, this.priorityLevel);
    }
}