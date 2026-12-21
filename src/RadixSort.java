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
}
