public class MajorityElement {
    public static void main(String[] args) {
        int[] arr = {3, 3, 4, 2, 3, 3, 3};

        int candidate = arr[0];
        int count = 0;

        for (int value : arr) {
            if (count == 0) {
                candidate = value;
            }

            if (value == candidate) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;
        for (int value : arr) {
            if (value == candidate) {
                count++;
            }
        }

        if (count > arr.length / 2) {
            System.out.println("Majority Element: " + candidate);
        } else {
            System.out.println("No majority element");
        }
    }
}
