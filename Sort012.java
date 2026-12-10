public class Sort012 {
    public static void main(String[] args) {
        int[] arr = {0, 2, 1, 2, 0, 1, 1, 0};

        int low = 0;
        int middle = 0;
        int high = arr.length - 1;

        while (middle <= high) {
            if (arr[middle] == 0) {
                int temp = arr[low];
                arr[low] = arr[middle];
                arr[middle] = temp;
                low++;
                middle++;
            } else if (arr[middle] == 1) {
                middle++;
            } else {
                int temp = arr[middle];
                arr[middle] = arr[high];
                arr[high] = temp;
                high--;
            }
        }

        System.out.print("Sorted Array: ");
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
