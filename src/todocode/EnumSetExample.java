package todocode;

import java.util.EnumSet;

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

public class EnumSetExample {
    public static void main(String[] args) {
        // Create an EnumSet containing specific days
        EnumSet<Day> weekend = EnumSet.of(Day.SATURDAY, Day.SUNDAY);

        // All Days
        EnumSet<Day> allDays = EnumSet.allOf(Day.class);

        // Empty Set
        EnumSet<Day> emptySet = EnumSet.noneOf(Day.class);

        // Range of enums
        EnumSet<Day> weekDays = EnumSet.range(Day.MONDAY, Day.FRIDAY);

        System.out.println("Weekend: " + weekend);
        System.out.println("All Days: " + allDays);
        System.out.println("Empty Set: " + emptySet);
        System.out.println("Weekdays: " + weekDays);

        // Add elements
        emptySet.add(Day.MONDAY);
        emptySet.add(Day.FRIDAY);
        System.out.println("After adding: " + emptySet);

        // Remove elements
        weekDays.remove(Day.WEDNESDAY);
        System.out.println("Weekdays after removal: " + weekDays);

        // Checking membership
        System.out.println("Does weekend contain SUNDAY? " + weekend.contains(Day.SUNDAY));

    }
}
