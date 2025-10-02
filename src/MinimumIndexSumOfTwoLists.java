import java.util.*;

public class MinimumIndexSumOfTwoLists {
    public static void main(String[] args){
        String[] list1 = {"happy", "sad", "good"};
        String[] list2 = {"sad", "happy", "good"};
        Map<String, Integer> map = new HashMap<>();
        for(int i=0; i<list1.length; i++){
            map.put(list1[i], i);
        }

        int finalSum = Integer.MAX_VALUE;
        List<String> finalResult = new ArrayList<>();
        for(int j=0; j<list2.length ;j++){
            if(map.containsKey(list2[j])){
                int indexSum = j + map.get(list2[j]);
                if(indexSum < finalSum){
                    finalResult.clear();
                    finalResult.add(list2[j]);
                    finalSum = indexSum;
                }else if(indexSum == finalSum){
                    finalResult.add(list2[j]);
                }
            }
        }
        System.out.println(Arrays.toString(finalResult.toArray(new String[0])));
    }
}
