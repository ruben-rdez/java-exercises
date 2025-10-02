import java.util.*;
import java.util.stream.Collectors;

public class Solution2 {
    public static void main(String[] args) {
        ArrayList<Integer> myList = new ArrayList<>(Arrays.asList(1,2,3,4,5));
        String myString = "Hello";

        ArrayList<Integer> sliceList = new ArrayList<>(myList.subList(2, 4));
        String sliceString = myString.substring(1, 3);

        ArrayList<Integer> concatenateList = new ArrayList<>(myList);
        concatenateList.addAll(Arrays.asList(6,7,8));
        String concatenateString = myString + " World";

        int indexList = myList.indexOf(3);
        int indexString = myString.indexOf('e');

        ArrayList<Integer> sortedList = new ArrayList<>(myList);
        sortedList.sort(Collections.reverseOrder());

        StringBuilder stringBuilder = new StringBuilder(myString);
        stringBuilder.append(" World");
        stringBuilder.insert(5, ",");
        String finalString = stringBuilder.toString();
        System.out.println(finalString);

        String greetingString = "Hello, World!";
        char firstChar = greetingString.charAt(0);
        char lastChar = greetingString.charAt(greetingString.length() - 1);
        String lowerCaseString = greetingString.toLowerCase();

        ArrayList<String> fruits = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry"));
        fruits.add("Date");
        fruits.add(1, "Blueberry");
        fruits.remove("Banana");

        String firstFruit = fruits.get(0);
        String lastFruit = fruits.get(fruits.size() - 1);

        String[] fruitArray = {"Kiwi", "Lemon", "Mango"};
        ArrayList<String> fruitList = new ArrayList<>(Arrays.asList(fruitArray));
        String[] newFruitArray = fruitList.toArray(new String[0]);

        List<String> friends = new ArrayList<>();
        friends.add("Alice");
        friends.add("Bob");
        friends.add("Charlie");
        friends.add("David");
        for(String friend: friends) {
            System.out.println(friend);
        }

        String word = "Suki";
        for(char ch: word.toCharArray()) {
            System.out.println(ch);
        }

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        int total = 0;
        for(int number: numbers) {
            total += number;
        }
        System.out.println(total);

        String text = "tutsis";
        int vowelCount = 0;
        for(char c: text.toCharArray()) {
            if("aeiou".indexOf(c) != -1) {
                vowelCount++;
            }
        }
        System.out.println(vowelCount);

        ArrayList<Integer> numbs = new ArrayList<>(Arrays.asList(1, 3, 7, 9, 12, 15));
        for(int i = 0; i < numbs.size(); i++) {
            if(numbs.get(i) % 2 == 0) {
                System.out.println("The first even number is: " + numbs.get(i));
                break;
            }
            System.out.println("Number: " + numbers.get(i));
        }

        for (int i = 0; i < 6; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println(i);
        }

        char c = 'a';
        int asciiVal = (int) c;
        System.out.println("The ASCII value of " + c + " is: " + asciiVal);

        int asciiVal2 = 65;
        char c2 = (char) asciiVal2;
        System.out.println("The character of ASCII value " + asciiVal + " is: " + c2);

        String text2 = "Hello, Java!";
        int index = 9;

        char c3 = text2.charAt(index);
        System.out.println("The character at index " + index + " is: " + c3);

        String s = "mark";
        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i < sb.length(); i++) {
            sb.setCharAt(i, Character.toUpperCase(sb.charAt(i)));
        }
        System.out.println(sb.toString());  // Prints: 'MARK'

        s = "Mark";
        sb = new StringBuilder(s);
        for (int i = 0; i < sb.length(); i++) {
            sb.setCharAt(i, Character.toLowerCase(sb.charAt(i)));
        }
        System.out.println(sb.toString());

        System.out.println(Character.isLetter('C'));  // Prints: true
        System.out.println(Character.isLetter('+'));  // Prints: false

        System.out.println(Character.isDigit('9'));  // Prints: true
        System.out.println(Character.isDigit('D'));  // Prints: false

        System.out.println(Character.isLetterOrDigit('6'));  // Prints: true
        System.out.println(Character.isLetterOrDigit('k'));  // Prints: true
        System.out.println(Character.isLetterOrDigit('?'));  // Prints: false

        String sentence = "Java is an amazing language!";
        String[] tokens = sentence.split(" ");
        for(String token: tokens) {
            System.out.println(token);
        }

        StringTokenizer tokenizer = new StringTokenizer(sentence, " ");
        while(tokenizer.hasMoreTokens()) {
            System.out.println(tokenizer.nextToken());
        }

        String str1 = "Hello,";
        String str2 = " World!";
        StringBuilder sb2 = new StringBuilder(str1);
        sb2.append(str2);
        System.out.println(sb2.toString());

        ArrayList<String> strings = new ArrayList<>(Arrays.asList("Hello", " World!", " Java", " Streams!"));
        String result = strings.stream().collect(Collectors.joining());
        System.out.println(result);

        String numStr = "123";
        int num = Integer.parseInt(numStr);
        System.out.println(num);  // Output: 123

        String floatStr = "3.14";
        float pi = Float.parseFloat(floatStr);
        System.out.println(pi);  // Output: 3.14

        int age = 20;
        String ageStr = String.valueOf(age);
        System.out.println("I am " + ageStr + " years old.");

        String numbers2 = "1,2,3,4,6";
        String[] numArray = numbers2.split(",");
        int sum = 0;

        for (String numStr2 : numArray) {
            sum += Integer.parseInt(numStr2);
        }

        float average = (float) sum / numArray.length;
        System.out.println("The average is " + average);
    }
}
