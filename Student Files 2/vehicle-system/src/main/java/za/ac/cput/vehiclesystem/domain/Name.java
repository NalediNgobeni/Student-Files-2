package za.ac.cput.vehiclesystem.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class Name  {

    private String firstName;
    private String middleName;
    private String lastName;

    protected Name() {}

    private Name(Builder builder) {
        this.firstName = builder.firstName;
        this.middleName = builder.middleName;
        this.lastName = builder.lastName;
    }

    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getLastName() { return lastName; }

    @Override
    public String toString() {
        return "Name{" +
                "firstName='" + firstName + '\'' +
                ", middleName='" + middleName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }

    public static class Builder {
        private String firstName;
        private String middleName;
        private String lastName;

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder middleName(String middleName) {
            this.middleName = middleName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Name build() {

            if (firstName == null || firstName.trim().isEmpty()) return null;
            if (lastName == null || lastName.trim().isEmpty()) return null;

            return new Name(this);
        }
    }
}