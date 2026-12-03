
public class secondLargest {
    public static int secondLargest(int[] a) {
        int largest = -1;
        int second = -1;

        for (int count = 0; count < a.length; count++) {
            int current = a[count];

            if (current > largest) {
                second = largest;
                largest = current;
            } else if (current > second && current != largest) {
                second = current;
            }
        }

        return second;
    }
}