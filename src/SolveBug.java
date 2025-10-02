public class SolveBug {

    public static void solution(int N) {
        int enable_print = 0; // 🔧 Line 1: initialize as flag (not N % 10)
        while (N > 0) {
            if (enable_print == 0 && N % 10 != 0) {
                enable_print = 1;
            }
            if (enable_print == 1) { // 🔧 Line 2: remove "else", change to plain "if"
                System.out.println(N % 10);
            }
            N = N / 10;
        }
    }

    public static void main(String[] args) {
        int number = 1023000;
        solution(number);
    }
}
