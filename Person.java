// Ek group member (person) ko represent karta hai
public class Person {

    private String name;

    public Person(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Person name khali nahi ho sakta.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    // Do Person barabar hain agar naam same ho (case-insensitive)
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Person)) {
            return false;
        }
        Person p = (Person) other;
        return name.equalsIgnoreCase(p.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return name;
    }
}
