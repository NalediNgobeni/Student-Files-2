package za.ac.cput.vehiclesystem.domain;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Vehicle {

    @Id
    protected String vehicleId;

    protected String model;
    protected double price;

    @ManyToOne
    @JoinColumn(name = "agentId")
    protected Agent agent;

    protected Vehicle() {}

    protected Vehicle(Builder<?> builder) {
        this.vehicleId = builder.vehicleId;
        this.model = builder.model;
        this.price = builder.price;
        this.agent = builder.agent;
    }

    public String getVehicleId() { return vehicleId; }
    public String getModel() { return model; }
    public double getPrice() { return price; }
    public Agent getAgent() { return agent; }

    @Override
    public abstract String toString();


    public abstract static class Builder<T extends Builder<T>> {
        private String vehicleId;
        private String model;
        private double price;
        private Agent agent;


        public T vehicleId(String vehicleId) {
            this.vehicleId = vehicleId;
            return (T) this;
        }

        @SuppressWarnings("unchecked")
        public T model(String model) {
            this.model = model;
            return (T) this;
        }


        public T price(double price) {
            this.price = price;
            return (T) this;
        }


        public T agent(Agent agent) {
            this.agent = agent;
            return (T) this;
        }

        protected boolean isBaseValid() {
            if (vehicleId == null || vehicleId.trim().isEmpty()) return false;
            if (model == null || model.trim().isEmpty()) return false;
            if (price <= 0) return false;
            if (agent == null) return false;
            return true;
        }

        public abstract Vehicle build();
    }
}