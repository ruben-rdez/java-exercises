package patterns.singleton;

import java.lang.reflect.Constructor;

public class ReflectionSingleton {
    public static void main(String[] args) {
        Singleton singleton1 = Singleton.INSTANCE;
        try{
            Constructor<?>[] declaredConstructors = Singleton.class.getDeclaredConstructors();
            for(Constructor<?> constructor:declaredConstructors){
                constructor.setAccessible(true);
                Singleton singleton2 = (Singleton) constructor.newInstance();
                singleton2.doSomething();
            }

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        singleton1.doSomething();
    }
}
