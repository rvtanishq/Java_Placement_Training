import java.util.*;

public class freqhash {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 1, 2, 3, 4, 5};

        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int num : arr) {

            if(freqMap.containsKey(num)) {
                freqMap.put(num, freqMap.get(num) + 1);
            }
            else {
                freqMap.put(num, 1);
            }
        }

        System.out.println("Frequency of elements: " + freqMap);
    }
}