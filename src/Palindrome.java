public class Palindrome {
    public static void main(String[] args) {
        String str = "A man, a plan, a canal: Panama";
        boolean isPalindrome = isPalindromeClean(str);
        System.out.println("\"" + str + "\" is palindrome? " + isPalindrome);
    }

    public static boolean isPalindromeClean(String str){
        str = str.replaceAll("[^A-Za-z0-9]", "").toLowerCase(); // Remove non-alphanumeric and lowercase it
        int left = 0, right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

}
