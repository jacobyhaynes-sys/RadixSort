public class RadixSort {
    public static int findMax(Integer[] mmax) {
        int i = 1;
        int max = mmax[0];

        for (; i < mmax.length; i++) {
            if (mmax[i] > max) {
                max = mmax[i];
            }

        }
        return max;
    }

    public static int getDigit(int number, long exponent) {
        long result = number / exponent;
        long digit = result % 10;

        return (int) digit;

    }

    public static int[] countDigits(Integer[] numbers, long exponent) {
        int[] count = new int[10];

        for (int i = 0; i < numbers.length; i++) {
            int digit = getDigit(numbers[i], exponent);
            count[digit]++;
        }
        return count;
    }

    public static int[] cumulativeCount(int[] count) {
        for (int i = 1; i < count.length; i++) {
            count[i] = count[i] + count[i - 1];
        }
        return count;
    }

    public static Integer[] buildOutput(Integer[] numbers, int[] count, long exponent) {

        Integer[] output = new Integer[numbers.length];

        for (int i = numbers.length - 1; i >= 0; i--) {
            int digit = getDigit(numbers[i], exponent);
            int position = count[digit] - 1;
            count[digit]--;
            output[position] = numbers[i];

            // System.out.println(
            // "Number: " + numbers[i] +
            // " | Digit: " + digit +
            // " | Position: " + position

        }
        return output;
    }

    public static void copyOutput(Integer[] numbers, Integer[] output) {
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = output[i];

        }
    }

    public static void countingSort(Integer[] numbers, long exponent) {

        int[] count = countDigits(numbers, exponent);
        cumulativeCount(count);
        Integer[] output = buildOutput(numbers, count, exponent);
        copyOutput(numbers, output);
    }

    public static void radixSort(Integer[] numbers) {

        int max = findMax(numbers);
        for (long exponent = 1; max / exponent > 0; exponent *= 10) {
            countingSort(numbers, exponent);
        }

    }

}
