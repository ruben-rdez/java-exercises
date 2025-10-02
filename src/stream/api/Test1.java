package stream.api;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toMap;

public class Test1 {

    record Car(String type, String make, String model, Integer engineCapacity) {}

    public static void main(String[] args){
        List<Car> cars = List.of(
            new Car("Sedan", "Toyota", "Camry", 2500),
            new Car("SUV", "Toyota", "Highlander", 3500),
            new Car("Sedan", "Toyota", "Corolla", 1800),
            new Car("SUV", "Toyota", "RAV4", 2500),
            new Car("Sedan", "Honda", "Accord", 2400),
            new Car("SUV", "Honda", "Pilot", 3500),
            new Car("Sedan", "Honda", "Civic", 1800),
            new Car("SUV", "Honda", "CR-V", 2400)
        );

        List<Car> sedan = cars.stream().filter(car -> car.type().equals("Sedan")).toList();
        System.out.println(sedan);

        List<String> makeCars = cars.stream().map(Car::make).distinct().toList();
        System.out.println(makeCars);

        List<String> makeModel = cars.stream().flatMap(car -> Stream.of(car.make(), car.model())).toList();
        System.out.println(makeModel);

        Stream<Integer> integerStream = Stream.of(10, 11, 12, 13, 14);
        Stream<Integer> filteringInteger = integerStream.filter(i -> {
            System.out.println("Filtering integer");
            return i % 2 == 0;
        });
        System.out.println("Count = " + filteringInteger.count());

        Map<Boolean, List<Car>> suvList = cars.stream()
                .collect(Collectors.partitioningBy(car -> car.type.equals("SUV")));
        System.out.println(suvList);

        //(type, (make, engineCapacity))
        Map<String, Map<String, List<Integer>>> typeMakeEngineCapacity = cars.stream()
                .collect(Collectors.groupingBy(Car::type,
                        Collectors.groupingBy(Car::make,
                                Collectors.mapping(Car::engineCapacity, Collectors.toList()))));
        System.out.println(typeMakeEngineCapacity);

//        Map<String, Map<String, Integer>> collected = cars.stream()
//                .collect(Collectors.groupingBy(Car::type, toMap(Car::make, Car::engineCapacity)));
//        System.out.println(collected);

        cars.parallelStream().forEach(car -> {
            System.out.println(Thread.currentThread().getName() + " - " + car);
        });
    }
}
