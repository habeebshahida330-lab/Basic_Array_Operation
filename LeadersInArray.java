public class LeadersInArray {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};

        System.out.print("Leaders: ");
        int rightMaximum = arr[arr.length - 1];
        System.out.print(rightMaximum + " ");

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] > rightMaximum) {
                System.out.print(arr[i] + " ");
                rightMaximum = arr[i];
            }
        }
        System.out.println();
    }
}
