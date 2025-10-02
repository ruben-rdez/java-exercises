package todocode;

class Vehicle {
    static void start() {
        System.out.println("Vehicle is starting");
    }

    void fuel() {
        System.out.println("Vehicle uses fuel");
    }
}

class Car extends Vehicle {
    static void start() {
        System.out.println("Car is starting");
    }

    @Override
    void fuel() {
        System.out.println("Car uses petrol");
    }

    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();
        v.fuel();
    }
}
