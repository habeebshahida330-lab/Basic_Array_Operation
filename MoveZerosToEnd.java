public class MoveZerosToEnd {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0, 5};
        int position = 0;

        for (int value : arr) {
            if (value != 0) {
                arr[position++] = value;
            }
        }

        while (position < arr.length) {
            arr[position++] = 0;
        }

        System.out.print("Zeros Moved to End: ");
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
