public class BuilderPattern {
    public static void main(String[] args){
        Car car1 = new Car.CarBuilder()
                .setEngine("V8")
                .setWheels(4)
                .setSunroof(true)
                .build();

        Car car2 = new Car.CarBuilder()
                .setEngine("Electric")
                .setWheels(4)
                .setSunroof(false)
                .build();

        System.out.println(car1);
        System.out.println(car2);
    }
}
