import java.util.Arrays;

public class insertionSort {

    public static int insertionSort(int[] a) {
        int shifts = 0;

        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;

            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                shifts++;
                j--;
            }

            a[j + 1] = key;
            System.out.println("After pass " + i + ": " + Arrays.toString(a));
        }

        return shifts;
    }

    public static void main(String[] args) {
        System.out.println("--- Case 1: {5, 2, 4, 6, 1, 3} ---");
        int[] a1 = {5, 2, 4, 6, 1, 3};
        int s1 = insertionSort(a1);
        System.out.println("Shifts: " + s1 + ", Sorted: " + Arrays.toString(a1));

        System.out.println("--- Case 2: already sorted {1, 2, 3} ---");
        int[] a2 = {1, 2, 3};
        int s2 = insertionSort(a2);
        System.out.println("Shifts: " + s2 + ", Sorted: " + Arrays.toString(a2));

        System.out.println("--- Case 3: reverse sorted {5, 4, 3, 2, 1} ---");
        int[] a3 = {5, 4, 3, 2, 1};
        int s3 = insertionSort(a3);
        System.out.println("Shifts: " + s3 + ", Sorted: " + Arrays.toString(a3));

        System.out.println("--- Case 4: edge case empty {} ---");
        int[] a4 = {};
        int s4 = insertionSort(a4);
        System.out.println("Shifts: " + s4 + ", Sorted: " + Arrays.toString(a4));
    }
}

