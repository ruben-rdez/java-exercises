package patterns.singleton;

public class CloneSingleton {
    public static void main(String[] args) {
        Singleton singleton1 = Singleton.INSTANCE;
        //Singleton singleton2 = (Singleton) singleton1.clone();

        System.out.println("singleton1 hashCode: " + singleton1.hashCode());
        //System.out.println("singleton2 hashCode: " + singleton2.hashCode());
        //System.out.println(singleton1.hashCode() == singleton2.hashCode());
    }
}
