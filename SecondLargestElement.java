public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34, 35};

        Integer largest = null;
        Integer secondLargest = null;

        for (int value : arr) {
            if (largest == null || value > largest) {
                secondLargest = largest;
                largest = value;
            } else if (value != largest && (secondLargest == null || value > secondLargest)) {
                secondLargest = value;
            }
        }

        if (secondLargest == null) {
            System.out.println("No second-largest distinct element");
        } else {
            System.out.println("Second Largest Distinct Element: " + secondLargest);
        }
    }
}
