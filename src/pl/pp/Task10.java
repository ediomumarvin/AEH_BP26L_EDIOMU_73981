package pl.pp;
public class Task10 {
    public static int[] countAndSumElements(int[] input) {
        if (input == null || input.length == 0) {
            return new int[0];
        }
        int negativeCount = 0;
        int positiveSum = 0;
        for (int i = 0; i < input.length; i++) {
            if (input[i] < 0) {
                negativeCount++;
            } else if (input[i] > 0) {
                positiveSum += input[i];
            }
        }
        return new int[]{negativeCount, positiveSum};
    }
}