public class Car {
    private String engine;
    private int wheels;
    private boolean sunroof;

    private Car(CarBuilder carBuilder){
        this.engine = carBuilder.engine;
        this.wheels = carBuilder.wheels;
        this.sunroof = carBuilder.sunroof;
    }

    @Override
    public String toString() {
        return "Car [engine=" + engine + ", wheels=" + wheels + ", sunroof=" + sunroof + "]";
    }

    public static class CarBuilder {
        private String engine;
        private int wheels;
        private boolean sunroof;

        public CarBuilder setEngine(String engine){
            this.engine = engine;
            return this;
        }

        public CarBuilder setWheels(int wheels){
            this.wheels = wheels;
            return this;
        }

        public CarBuilder setSunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}
