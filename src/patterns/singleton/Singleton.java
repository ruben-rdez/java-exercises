package patterns.singleton;

public enum Singleton {
    INSTANCE;

    public void doSomething() {
        System.out.println("Singleton: " + this.hashCode());
    }
}
