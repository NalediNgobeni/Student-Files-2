package za.ac.cput.vehiclesystem.domain;

import jakarta.persistence.Entity;

@Entity
public class Car extends Vehicle {

    private int numberOfDoors;

    protected Car() {}

    private Car(Builder builder) {
        super(builder);
        this.numberOfDoors = builder.numberOfDoors;
    }

    public int getNumberOfDoors() { return numberOfDoors; }

    @Override
    public String toString() {
        return "Car{" +
                "vehicleId='" + vehicleId + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", agent=" + agent +
                ", numberOfDoors=" + numberOfDoors +
                '}';
    }

    public static class Builder extends Vehicle.Builder<Builder> {
        private int numberOfDoors;

        public Builder numberOfDoors(int numberOfDoors) {
            this.numberOfDoors = numberOfDoors;
            return this;
        }

        @Override
        public Car build() {
            if (!isBaseValid()) return null;
            if (numberOfDoors <= 0) return null;
            return new Car(this);
        }
    }
}