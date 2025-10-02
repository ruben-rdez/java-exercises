package patterns;

public class ThreadSafeLazySingleton {
    //volatile ensures visibility across threads
    private static volatile ThreadSafeLazySingleton instance;

    private ThreadSafeLazySingleton() {
    }

    public static ThreadSafeLazySingleton getInstance() {
        if (instance == null) {
            synchronized (ThreadSafeLazySingleton.class) {
                if (instance == null) {
                    instance = new ThreadSafeLazySingleton();
                }
            }
        }
        return instance;
    }
}
