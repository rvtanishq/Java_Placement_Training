
import java.util.Arrays;

public class presuff {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        long[] sufixSum = new long[arr.length];

        sufixSum[arr.length - 1] = arr[arr.length - 1];

        for (int i = arr.length - 2; i >= 0; i--) {
            sufixSum[i] = sufixSum[i + 1] + arr[i];
        }

        System.out.println("Suffix Sum Array: " + Arrays.toString(sufixSum));
    }
}
