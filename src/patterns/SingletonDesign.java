package patterns;

public class SingletonDesign {

    private static SingletonDesign instance;
    private static final SingletonDesign instanceEager = new SingletonDesign();

    private SingletonDesign(){
    }

    //Lazy Implementation
    public static SingletonDesign getInstance(){
        if(instance == null) {
            synchronized (SingletonDesign.class) {
                if (instance == null) {
                    instance = new SingletonDesign();
                }
            }
        }
        return instance;
    }

    //Eager Implementation
    public static SingletonDesign getInstanceEager(){
        return instanceEager;
    }
}
