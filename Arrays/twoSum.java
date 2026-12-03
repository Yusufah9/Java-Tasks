import java.util.Arrays;

public class twoSum {

    public static int[] twoSum(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] + a[j] == target) {
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {-1, -1};
    }

    public static void main(String[] args) {
        System.out.println("{2,7,11,15}, 9 -> " + Arrays.toString(twoSum(new int[] {2, 7, 11, 15}, 9)));
        System.out.println("{3,2,4}, 6 -> " + Arrays.toString(twoSum(new int[] {3, 2, 4}, 6)));
        System.out.println("{1,2}, 10 -> " + Arrays.toString(twoSum(new int[] {1, 2}, 10)));
        System.out.println("{}, 5 -> " + Arrays.toString(twoSum(new int[] {}, 5)));
    }
}

