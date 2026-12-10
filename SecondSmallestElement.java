public class SecondSmallestElement {
    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34, 1};

        Integer smallest = null;
        Integer secondSmallest = null;

        for (int value : arr) {
            if (smallest == null || value < smallest) {
                secondSmallest = smallest;
                smallest = value;
            } else if (value != smallest && (secondSmallest == null || value < secondSmallest)) {
                secondSmallest = value;
            }
        }

        if (secondSmallest == null) {
            System.out.println("No second-smallest distinct element");
        } else {
            System.out.println("Second Smallest Distinct Element: " + secondSmallest);
        }
    }
}
