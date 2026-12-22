import java.util.Arrays;

public class RadixSortTest {
    public static void displayTest(Integer[] numbers, int testNumber) {

        System.out.println("Radix Sort " + testNumber + " - Module 5");
        System.out.println("---------------------");
        // System.out.println("Maximum value: " + RadixSort.findMax(numbers));

        System.out.println("Before Radix Sort:");
        System.out.println(Arrays.toString(numbers));
        RadixSort.radixSort(numbers);
        System.out.println("After Radix Sort:");
        System.out.println(Arrays.toString(numbers));

    }

    public static void main(String[] args) {

        Integer[] numbers0 = { 783, 99, 472, 182, 264, 543, 356, 295, 692, 491, 94 };
        Integer[] numbers1 = { 13, 254, 15, 133, 57 };
        Integer[] numbers2 = { 92, 24, 16 };
        Integer[] numbers3 = { 13, 26, 94 };
        Integer[] numbers4 = { 45 };
        Integer[] numbers5 = { 222, 45, 222 };
        Integer[] numbers6 = { 0, 0, 0 };
        Integer[] numbers7 = { 10000, 5, 999, 10, 0 };
        Integer[] numbers8 = { 2147483647, 1, 999, 0 };
        Integer[] numbers9 = {};

        displayTest(numbers0, 0);
        displayTest(numbers1, 1);
        displayTest(numbers2, 2);
        displayTest(numbers3, 3);
        displayTest(numbers4, 4);
        displayTest(numbers5, 5);
        displayTest(numbers6, 6);
        displayTest(numbers7, 7);
        displayTest(numbers8, 8);
        displayTest(numbers9, 9);

        // System.out.println(RadixSort.getDigit(783, 1));
        // System.out.println(Arrays.toString(RadixSort.countDigits(numbers0, 100)));

        // int[] frequencies = RadixSort.countDigits(numbers0, 100);
        // System.out.println(Arrays.toString(frequencies));
        // System.out.println(Arrays.toString(RadixSort.cumulativeCount(frequencies)));

        // frequencies = RadixSort.countDigits(numbers0, 1);
        // int[] cumulative = RadixSort.cumulativeCount(frequencies);
        // Integer[] output = RadixSort.buildOutput(numbers0, cumulative, 1);
        // System.out.println(Arrays.toString(output));

        // System.out.println("Before copying:");
        // System.out.println(Arrays.toString(numbers0));
        // RadixSort.copyOutput(numbers0, output);
        // System.out.println("After copying:");
        // System.out.println(Arrays.toString(numbers0));

        // Integer[] sortTest = { 783, 99, 472, 182, 264, 543, 356, 295, 692, 491, 94 };

        // System.out.println("Original array:");
        // System.out.println(Arrays.toString(sortTest));

        // RadixSort.countingSort(sortTest, 1);
        // System.out.println("Ones digit:");
        // System.out.println(Arrays.toString(sortTest));

        // RadixSort.countingSort(sortTest, 10);
        // System.out.println("Tens digit:");
        // System.out.println(Arrays.toString(sortTest));

        // RadixSort.countingSort(sortTest, 100);
        // System.out.println("Hundreds digit:");
        // System.out.println(Arrays.toString(sortTest));

    }
}