package za.ac.cput.vehiclesystem.domain;

import jakarta.persistence.*;

@Entity
public class Agent {

    @Id
    private String agentId;

    @Embedded
    private Name name;

    private String email;
    private String mobile;

    protected Agent() {}

    private Agent(Builder builder) {
        this.agentId = builder.agentId;
        this.name = builder.name;
        this.email = builder.email;
        this.mobile = builder.mobile;
    }

    public String getAgentId() { return agentId; }
    public Name getName() { return name; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }

    @Override
    public String toString() {
        return "Agent{" +
                "agentId='" + agentId + '\'' +
                ", name=" + name +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                '}';
    }

    public static class Builder {
        private String agentId;
        private Name name;
        private String email;
        private String mobile;

        public Builder agentId(String agentId) {
            this.agentId = agentId;
            return this;
        }

        public Builder name(Name name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder mobile(String mobile) {
            this.mobile = mobile;
            return this;
        }

        public Agent build() {
            // Validate mandatory fields
            if (agentId == null || agentId.trim().isEmpty()) return null;
            if (name == null) return null;
            if (email == null || email.trim().isEmpty()) return null;
            if (mobile == null || mobile.trim().isEmpty()) return null;


            if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) return null;


            if (!mobile.matches("^\\d{10}$")) return null;

            return new Agent(this);
        }
    }
}