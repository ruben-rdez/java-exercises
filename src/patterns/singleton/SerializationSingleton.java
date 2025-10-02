package patterns.singleton;

import java.io.*;

public class SerializationSingleton {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
       Singleton singleton1 = Singleton.INSTANCE;

       //Serialize the instance
       try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("singleton.ser"))) {
           oos.writeObject(singleton1);
       }

        //Deserialize the instance
        Singleton singleton2;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("singleton.ser"))) {
            singleton2 = (Singleton) ois.readObject();
        }

        System.out.println("singleton1 hashCode: " + singleton1.hashCode());
        System.out.println("singleton2 hashCode: " + singleton2.hashCode());
        System.out.println(singleton1.hashCode() == singleton2.hashCode());

    }
}
