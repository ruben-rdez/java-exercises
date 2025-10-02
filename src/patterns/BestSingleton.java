package patterns;

import java.io.Serializable;

public class BestSingleton implements Serializable, Cloneable {

    private static BestSingleton instance;

    //Private constructor to prevent instantiation
    private BestSingleton(){
        if(instance != null){
            throw new IllegalStateException("Singleton instance already created");
        }
    }

    //
    public static BestSingleton getInstance(){
        if(instance == null){
            synchronized (BestSingleton.class){
                if(instance == null){
                    instance = new BestSingleton();
                }
            }
        }
        return instance;
    }

    //Protect against serialization
    private Object readResolve(){
        return instance;
    }

    //Protect against cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cloning of singleton not allowed");
    }

    public void showMessage(){
        System.out.println("BestSingleton instance: " + instance.hashCode());
    }
}
