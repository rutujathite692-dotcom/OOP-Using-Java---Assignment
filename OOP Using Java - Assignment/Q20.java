import java.util.Arrays;

public class Q20 {
    public static <T extends Comparable<T>> T findMaximum(T[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty.");
        }
        T max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Integer[] intArr = {25, 14, 89, 42, 7};
        Double[] doubleArr = {12.5, 45.8, 33.2, 99.1, 67.4};
        String[] strArr = {"Apple", "Mango", "Banana", "Peach"};

        System.out.println("Integers      : " + Arrays.toString(intArr));
        System.out.println("Max Integer   : " + findMaximum(intArr));

        System.out.println("\nFloats/Doubles: " + Arrays.toString(doubleArr));
        System.out.println("Max Double    : " + findMaximum(doubleArr));

        System.out.println("\nStrings       : " + Arrays.toString(strArr));
        System.out.println("Max String    : " + findMaximum(strArr));
    }
}
