public class MaximumDifference {
    public static void main(String[] args) {
        int[] arr = {7, 1, 5, 3, 6, 4};

        int minimum = arr[0];
        int maximumDifference = arr[1] - arr[0];

        for (int i = 1; i < arr.length; i++) {
            int difference = arr[i] - minimum;
            if (difference > maximumDifference) {
                maximumDifference = difference;
            }
            if (arr[i] < minimum) {
                minimum = arr[i];
            }
        }

        System.out.println("Maximum Difference: " + maximumDifference);
    }
}
