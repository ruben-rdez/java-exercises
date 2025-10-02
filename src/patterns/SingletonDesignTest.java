package patterns;

import static patterns.SingletonDesign.getInstanceEager;
import static patterns.SingletonDesign.getInstance;

public class SingletonDesignTest {
    public static void main(String[] args){
//        SingletonDesign instance1 = new SingletonDesign();
//        SingletonDesign instance2 = new SingletonDesign();
//        System.out.println(instance1.hashCode());
//        System.out.println(instance2.hashCode());

        //Testing lazy implementation and synchronization
        SingletonDesign instance1 = SingletonDesign.getInstance();
        SingletonDesign instance2 = SingletonDesign.getInstance();
        System.out.println(instance1.hashCode());
        System.out.println(instance2.hashCode());

        //Testing eager implementation
        SingletonDesign instance3 = getInstanceEager();
        SingletonDesign instance4 = getInstanceEager();
        System.out.println(instance3.hashCode());
        System.out.println(instance4.hashCode());

    }
}
