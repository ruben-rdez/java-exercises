import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java8MethodCheatSheet {

    public static void main(String[] args){

        List<Employee> employees = EmployeeDatabase.getAllEmployees();

        //forEach
        employees.forEach(System.out::println);
        employees.stream().forEach(e -> System.out.println(e.getName()));

        //filter
        Map<Integer, String> development = employees.stream()
                .filter(e -> e.getDept().equals("Development") && e.getSalary() > 80000)
                .collect(Collectors.toMap(Employee::getId, Employee::getName));
        System.out.println(development);

        //map
        //distinct
        List<String> depts = employees.stream()
                .map(Employee::getDept)
                .distinct()
                .toList();
        System.out.println(depts);

        List<Stream<String>> projectNames = employees.stream()
                .map(e -> e.getProjects()
                        .stream().map(Project::getName))
                .toList();

        //flatMap
        List<String> projects = employees.stream()
                .flatMap(e -> e.getProjects()
                        .stream()
                        .map(Project::getName))
                .distinct()
                .toList();
        System.out.println(projects);

        //sorted
        List<Employee> employeeNames = employees.stream()
                .sorted(Collections.reverseOrder(Comparator.comparing(Employee::getName)))
                .toList();
        employeeNames.forEach(System.out::println);

        //min & max
        Optional<Employee> maxPaidEmployee = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
        System.out.println(maxPaidEmployee.get().getName());

        Optional<Employee> minPaidEmployee = employees.stream()
                .min(Comparator.comparingDouble(Employee::getSalary));
        System.out.println(minPaidEmployee.get().getName());

        //groupingBy
        Map<String, List<Employee>> employeeGroup = employees.stream()
                .collect(Collectors.groupingBy(Employee::getGender));
        System.out.println(employeeGroup);

        //Gender -> [names]
        Map<String, List<String>> employeeGender = employees.stream()
                .collect(Collectors.groupingBy(Employee::getGender,
                        Collectors.mapping(Employee::getName, Collectors.toList())));
        System.out.println(employeeGender);

        //Gender -> [Count]
        Map<String, Long> employeeGenderCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::getGender,
                        Collectors.counting()));
        System.out.println(employeeGenderCount);

        //findFirst
        Employee findFirstElement = employees.stream()
                .filter(e -> e.getDept().equals("Development"))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));

//        if(findFirstElement.isPresent()){
//            System.out.println(findFirstElement.get());
//        }
//        findFirstElement.ifPresent(e-> System.out.println(e.getName()));
        System.out.println(findFirstElement);

        //findAny
        Employee findAnyElement = employees.stream()
                .filter(e -> e.getDept().equals("Development"))
                .findAny()
                .orElseThrow(()->new IllegalArgumentException("Employee not found "));
        System.out.println(findAnyElement);

        //anyMatch(Predicate) , allMatch(Predicate) , noneMatch(Predicate)
        boolean anyMatch = employees.stream()
                .anyMatch(e -> e.getDept().equals("Sales"));
        System.out.println(anyMatch);

        boolean developmentEmpAllMatch = employees.stream()
                .allMatch(e -> e.getSalary()>50000);//55000
        System.out.println(developmentEmpAllMatch);

        boolean isNoneMatch = employees.stream()
                .noneMatch(e -> e.getDept().equals("HR"));
        System.out.println(isNoneMatch);

        //limit(long)
        List<Employee> topPaidEmployees = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(4)
                .toList();
        topPaidEmployees.forEach(e->System.out.println(e.getName()));

        //skip(long)
        List<Employee> skipEmployees = employees.stream().skip(10)
                .toList();
        //
//        forEach(Consumer)
//        filter(Predicate)
//        collect(Collector)
//        map(Function)
//        distinct()
//        flatMap(Function)
//        sorted(Comparator both ASC and DESC)
//        min() & max()
//        GroupBy
//        findFirst()
//        findAny()
//        anyMatch(Predicate)
//        allMatch(Predicate)
//        noneMatch(Predicate)
//        limit(long maxSize)
//        skip(long n)
    }
}
