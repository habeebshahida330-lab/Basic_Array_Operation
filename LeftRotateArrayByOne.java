public class LeftRotateArrayByOne {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        if (arr.length > 1) {
            int first = arr[0];
            for (int i = 0; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[arr.length - 1] = first;
        }

        System.out.print("Left Rotated by One: ");
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
