import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamsPart0 {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(123, 45, 167, 189, 12, 1234, 198, 102);
        List<String> fruits = Arrays.asList("Mango", "Apple", "Banana", "Kiwi");
        String str = "sukis";

        //1. Given a list of integers, find the total number of elements present in the list.
        long totalCount = numbers.size();
        System.out.println(totalCount);

        //2. Given a list of integers, find out all the numbers starting with 1.
        List<Integer> lstStartWith1 = numbers.stream()
                .filter(n -> String.valueOf(n).startsWith("1")).toList();
        System.out.println(lstStartWith1);

        //3. Find the frequency of each element in an array.
        Integer[] array = {1, 2, 3, 2, 4, 1, 5, 2, 3, 1, 4, 4, 5};
        Map<Integer, Long> frequencyMap = Arrays.stream(array)
                .collect(Collectors.groupingBy(a -> a, Collectors.counting()));
        System.out.println(frequencyMap);

        //4. Count the total number of vowels in a collection of strings
        long totalVowels = fruits.stream()
                .flatMapToInt(CharSequence::chars)//Flatten strings to a stream of characters
                .filter(f -> "aeiouAEIOU".indexOf(f) != -1)
                .count();
        System.out.println(totalVowels);

        //5. Count the occurrences of each character in a given string and return a map with character frequencies.
        Map<Character, Long> charFrequencyMap = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(charFrequencyMap);

        //6. Given a list of integers, sort all the values present in it in descending order.
        numbers.sort(Comparator.reverseOrder());
        System.out.println(numbers);

        //7. Given a list of strings, sort them according to increasing order of their length.
        List<String> sortedByLength = fruits.stream().sorted(Comparator.comparingInt(String::length)).toList();
        System.out.println(sortedByLength);

        //8. Given two lists of strings, merge them and remove duplicates.
        List<String> list1 = Arrays.asList("apple", "banana", "orange");
        List<String> list2 = Arrays.asList("banana", "grape", "kiwi");
        List<String> merged = Stream.concat(list1.stream(), list2.stream())
                .distinct()
                .toList();
        System.out.println(merged);

        //9. Find the sum of all digits of a number.
        int number = 12345;
        int sumOfDigits = String.valueOf(number).chars().map(Character::getNumericValue).sum();
        System.out.println("Sum of digits: " + sumOfDigits);

        //10. Merge two unsorted arrays into a single sorted array.
        int[] array1 = {5, 2, 8, 1, 7};
        int[] array2 = {4, 9, 3, 6, 10};
        int[] mergedAndSortedArray = IntStream.concat(Arrays.stream(array1), Arrays.stream(array2))
                .sorted().toArray();
        System.out.println("Merged and sorted array: " + Arrays.toString(mergedAndSortedArray));

        //11. Check if two strings are anagrams or not.
        String s1 = "listen";
        String s2 = "silent";
        s1 = Stream.of(s1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        s2 = Stream.of(s2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (s1.equals(s2))
            System.out.println("Two strings are anagrams");
        else
            System.out.println("Two strings are not anagrams");

        //12. Reverse each word of a string.
        String strHello = "Hello";
        String reversedStr = Arrays.stream(str.split(""))
                .map(w->new StringBuffer(w).reverse()).collect(Collectors.joining(" "));
        System.out.println("Reversed String: " + reversedStr);

        StringBuilder stringBuilder = new StringBuilder(strHello);
        System.out.println(stringBuilder.reverse().toString());

        //13. Check if a string is palindrome or not.
        boolean isPalindrome = IntStream.range(0, str.length() / 2)
                .noneMatch(index -> str.charAt(index) != str.charAt(str.length() - index - 1));
        if(isPalindrome)
            System.out.println(str + " is palindrome");
        else
            System.out.println(str + " is not palindrome");

        //14. Given a list of lists of strings, flatten it into a single list of unique words.
        List<List<String>> listOfLists = Arrays.asList(
                Arrays.asList("apple", "orange", "banana"),
                Arrays.asList("banana", "grape", "kiwi"),
                Arrays.asList("orange", "apple", "kiwi"));

        List<String> uniqueWords = listOfLists.stream().flatMap(List::stream).distinct().toList();
        System.out.println(uniqueWords);
    }
}
