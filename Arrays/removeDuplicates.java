import java.util.Arrays;

public class removeDuplicates {

    public static int removeDuplicates(int[] a) {
        if (a.length == 0) {
            return 0;
        }

        int writeIndex = 1;
        for (int readIndex = 1; readIndex < a.length; readIndex++) {
            if (a[readIndex] != a[writeIndex - 1]) {
                a[writeIndex] = a[readIndex];
                writeIndex++;
            }
        }

        return writeIndex;
    }

    public static void main(String[] args) {
        int[] a1 = { 1, 1, 2, 3, 3, 3, 4 };
        int len1 = removeDuplicates(a1);
        System.out.println("len=" + len1 + ", array=" + Arrays.toString(a1));

        int[] a2 = { 5, 5, 5 };
        int len2 = removeDuplicates(a2);
        System.out.println("len=" + len2 + ", array=" + Arrays.toString(a2));

        int[] a3 = {};
        int len3 = removeDuplicates(a3);
        System.out.println("len=" + len3 + ", array=" + Arrays.toString(a3));

        int[] a4 = { 7 };
        int len4 = removeDuplicates(a4);
        System.out.println("len=" + len4 + ", array=" + Arrays.toString(a4));
    }
}
