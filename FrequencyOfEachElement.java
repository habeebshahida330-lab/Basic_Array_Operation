public class FrequencyOfEachElement {
    public static void main(String[] args) {
        int[] arr = {10, 20, 20, 10, 10, 30, 40, 30};

        System.out.println("Frequency of Each Element:");
        for (int i = 0; i < arr.length; i++) {
            boolean counted = false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    counted = true;
                    break;
                }
            }

            if (!counted) {
                int frequency = 0;
                for (int value : arr) {
                    if (value == arr[i]) {
                        frequency++;
                    }
                }
                System.out.println(arr[i] + " occurs " + frequency + " times");
            }
        }
    }
}
