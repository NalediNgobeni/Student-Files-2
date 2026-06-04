package za.ac.cput.vehiclesystem.domain;

import jakarta.persistence.Entity;

@Entity
public class Motorcycle extends Vehicle {

    private int engineCapacity;

    protected Motorcycle() {}

    private Motorcycle(Builder builder) {
        super(builder);
        this.engineCapacity = builder.engineCapacity;
    }

    public int getEngineCapacity() { return engineCapacity; }

    @Override
    public String toString() {
        return "Motorcycle{" +
                "vehicleId='" + vehicleId + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", agent=" + agent +
                ", engineCapacity=" + engineCapacity +
                '}';
    }

    public static class Builder extends Vehicle.Builder<Builder> {
        private int engineCapacity;

        public Builder engineCapacity(int engineCapacity) {
            this.engineCapacity = engineCapacity;
            return this;
        }

        @Override
        public Motorcycle build() {
            if (!isBaseValid()) return null;
            if (engineCapacity <= 0) return null;
            return new Motorcycle(this);
        }
    }
}