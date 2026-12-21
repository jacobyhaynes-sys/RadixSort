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

}
