import java.util.Arrays;

public class rotate {

    public static void rotate(int[] a, int k) {
        if (a.length <= 1) {
            return;
        }

        k = k % a.length;
        if (k == 0) {
            return;
        }

        reverse(a, 0, a.length - 1);
        reverse(a, 0, k - 1);
        reverse(a, k, a.length - 1);
    }

    private static void reverse(int[] a, int left, int right) {
        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 4, 5, 6, 7};
        rotate(a1, 3);
        System.out.println("rotate by 3 -> " + Arrays.toString(a1));

        int[] a2 = {1, 2, 3, 4, 5, 6, 7};
        rotate(a2, 10);
        System.out.println("rotate by 10 -> " + Arrays.toString(a2));

        int[] a3 = {};
        rotate(a3, 4);
        System.out.println("empty array -> " + Arrays.toString(a3));

        int[] a4 = {9};
        rotate(a4, 5);
        System.out.println("single item -> " + Arrays.toString(a4));
    }
}

