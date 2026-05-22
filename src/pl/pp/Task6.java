package pl.pp;
public class Task6 {
    public static void main(String[] args) {
        int n = 10;
        long startIterative = System.nanoTime();
        long iterativeResult = factorialIterative(n);
        long endIterative = System.nanoTime();
        long iterativeTime = endIterative - startIterative;
        long startRecursive = System.nanoTime();
        long recursiveResult = factorialRecursive(n);
        long endRecursive = System.nanoTime();
        long recursiveTime = endRecursive - startRecursive;
        System.out.println("Iterative factorial of " + n + " = " + iterativeResult);
        System.out.println("Iterative execution time: " + iterativeTime + " ns");
        System.out.println();
        System.out.println("Recursive factorial of " + n + " = " + recursiveResult);
        System.out.println("Recursive execution time: " + recursiveTime + " ns");
    }
    public static long factorialIterative(int n) {
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }
    public static long factorialRecursive(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }
}
