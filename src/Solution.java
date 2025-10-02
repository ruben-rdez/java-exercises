import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'breakingRecords' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts INTEGER_ARRAY scores as parameter.
     */

    public static List<Integer> breakingRecords(List<Integer> scores) {
        // Write your code here
        int maxScore = scores.stream()
                .max(Comparator.comparingInt(Integer::intValue))
                .get();

        Long maxRecord = scores.stream()
                .filter(score -> score == maxScore)
                .count();

        int minScore = scores.stream()
                .min(Comparator.comparing(Integer::intValue)).get();

        Long minRecord = scores.stream()
                .filter(score -> score == minScore)
                .count();

        List<Integer> numberTimes = new ArrayList<>();
        numberTimes.add(minRecord.intValue());
        numberTimes.add(maxRecord.intValue());

        return numberTimes;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        //BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        //BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        //int n = Integer.parseInt(bufferedReader.readLine().trim());

//        List<Integer> scores = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
//                .map(Integer::parseInt)
//                .collect(toList());
        List<Integer> scores = new ArrayList<>(Arrays.asList(10,5, 20, 20, 4, 5, 2, 25, 1));
        List<Integer> result = Result.breakingRecords(scores);

//        bufferedWriter.write(
//                result.stream()
//                        .map(Object::toString)
//                        .collect(joining(" "))
//                        + "\n"
//        );
//
//        bufferedReader.close();
//        bufferedWriter.close();
        System.out.println(result);

    }
}
