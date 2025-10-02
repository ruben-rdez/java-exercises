package todocode;

public class Sample {
    static int staticCounter = 0;
    int instanceCounter = 0;

    public Sample() {
        staticCounter++;
        instanceCounter++;
    }

    void increment(){
        staticCounter++;
        instanceCounter++;
    }

    void printValues() {
        System.out.println("Static: " + staticCounter + ", Instance: " + instanceCounter);
    }

    public static void main(String[] args) {
        Sample s1 = new Sample();
        Sample s2 = new Sample();

        s1.increment();
        s2.increment();

        s1.printValues();
        s2.printValues();

        Sample s3 = new Sample();
        s3.printValues();
    }
}
