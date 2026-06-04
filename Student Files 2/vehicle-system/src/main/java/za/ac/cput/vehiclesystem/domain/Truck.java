package za.ac.cput.vehiclesystem.domain;

import jakarta.persistence.Entity;

@Entity
public class Truck extends Vehicle {

    private double loadCapacity;

    protected Truck() {}

    private Truck(Builder builder) {
        super(builder);
        this.loadCapacity = builder.loadCapacity;
    }

    public double getLoadCapacity() { return loadCapacity; }

    @Override
    public String toString() {
        return "Truck{" +
                "vehicleId='" + vehicleId + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", agent=" + agent +
                ", loadCapacity=" + loadCapacity +
                '}';
    }

    public static class Builder extends Vehicle.Builder<Builder> {
        private double loadCapacity;

        public Builder loadCapacity(double loadCapacity) {
            this.loadCapacity = loadCapacity;
            return this;
        }

        @Override
        public Truck build() {
            if (!isBaseValid()) return null;
            if (loadCapacity <= 0) return null;
            return new Truck(this);
        }
    }
}