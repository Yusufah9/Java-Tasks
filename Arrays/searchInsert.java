public class searchInsert {

    public static int searchInsert(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (sorted[mid] == target) {
                return mid;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 6};
        System.out.println("target 5 -> " + searchInsert(arr, 5));
        System.out.println("target 2 -> " + searchInsert(arr, 2));
        System.out.println("target 7 -> " + searchInsert(arr, 7));
        System.out.println("target 0 -> " + searchInsert(arr, 0));
        System.out.println("empty array -> " + searchInsert(new int[] {}, 4));
    }
}

