package patterns.singleton;

public class TestSingleton {
    public static void main(String[] args) {
        Singleton singleton1 = Singleton.INSTANCE;
        singleton1.doSomething();

        Singleton singleton2 = Singleton.INSTANCE;
        singleton2.doSomething();

        System.out.println(singleton1.hashCode() == singleton2.hashCode());
    }
}
