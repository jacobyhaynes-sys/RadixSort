import java.util.Arrays;

public class RadixSortTest {
    public static void main(String[] args) {

        Integer[] numbers0 = { 783, 99, 472, 182, 264, 543, 356, 295, 692, 491, 94 };
        Integer[] numbers1 = { 13, 254, 15, 133, 57 };
        Integer[] numbers2 = { 92, 24, 16 };
        Integer[] numbers3 = { 13, 26, 94 };
        Integer[] numbers4 = { 45 };
        Integer[] numbers5 = { 222, 45, 222 };
        Integer[] numbers6 = { 0, 0, 0 };

        System.out.println("Radix Sort0 - Module 5");
        System.out.println("---------------------");
        System.out.println(Arrays.toString(numbers0));
        System.out.println("Maximum value: " + RadixSort.findMax(numbers0));

        System.out.println("Radix Sort1 - Module 5");
        System.out.println("---------------------");
        System.out.println(Arrays.toString(numbers1));
        System.out.println("Maximum value: " + RadixSort.findMax(numbers1));

        System.out.println("Radix Sort2 - Module 5");
        System.out.println("---------------------");
        System.out.println(Arrays.toString(numbers2));
        System.out.println("Maximum value: " + RadixSort.findMax(numbers2));

        System.out.println("Radix Sort3 - Module 5");
        System.out.println("---------------------");
        System.out.println(Arrays.toString(numbers3));
        System.out.println("Maximum value: " + RadixSort.findMax(numbers3));

        System.out.println("Radix Sort4 - Module 5");
        System.out.println("---------------------");
        System.out.println(Arrays.toString(numbers4));
        System.out.println("Maximum value: " + RadixSort.findMax(numbers4));

        System.out.println("Radix Sort5 - Module 5");
        System.out.println("---------------------");
        System.out.println(Arrays.toString(numbers5));
        System.out.println("Maximum value: " + RadixSort.findMax(numbers5));

        System.out.println("Radix Sort6 - Module 5");
        System.out.println("---------------------");
        System.out.println(Arrays.toString(numbers6));
        System.out.println("Maximum value: " + RadixSort.findMax(numbers6));

    }
}