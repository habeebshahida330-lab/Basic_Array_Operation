public class FindDuplicateElement {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 7, 8, 2, 3, 1};

        System.out.print("Duplicate Elements: ");
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            boolean duplicateAlreadyPrinted = false;

            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    duplicateAlreadyPrinted = true;
                    break;
                }
            }

            if (!duplicateAlreadyPrinted) {
                int frequency = 0;
                for (int value : arr) {
                    if (value == arr[i]) {
                        frequency++;
                    }
                }

                if (frequency > 1) {
                    System.out.print(arr[i] + " ");
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.print("None");
        }
        System.out.println();
    }
}
