public class RotateArrayByK {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};
        int k = 2;

        if (arr.length > 0) {
            k %= arr.length;
            int[] rotated = new int[arr.length];

            for (int i = 0; i < arr.length; i++) {
                rotated[i] = arr[(i + k) % arr.length];
            }

            arr = rotated;
        }

        System.out.print("Left Rotated by " + k + ": ");
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
