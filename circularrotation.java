public class circularrotation {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int rotations = 2;

        // Perform circular rotation
        for (int i = 0; i < rotations; i++) {
            int lastElement = arr[arr.length - 1];
            for (int j = arr.length - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }
            arr[0] = lastElement;
        }

        // Print the rotated array
        System.out.println("Array after " + rotations + " rotations: " + Arrays.toString(arr));
    }
}