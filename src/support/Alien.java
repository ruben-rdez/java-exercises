package support;

public class Alien {
    String name;

    public Alien(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Alien alien = (Alien) obj;
        return name.equals(alien.name);
    }

    @Override
    public String toString() {
        return "Alien{name='" + name + "'}";
    }
}
