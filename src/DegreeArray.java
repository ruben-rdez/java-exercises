public class DegreeArray {
    public static void main(String[] args){
        int[] arr = {1, 2, 2, 3, 4, 5, 5, 5, 5};
        int[] degree = new int[6];
        for(int i = 0; i < arr.length; i++){
            degree[arr[i]]++;
        }
        for(int i = 0; i < degree.length; i++){
            System.out.println("Degree of " + i + " is " + degree[i]);
        }
    }
}
