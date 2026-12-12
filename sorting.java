public class sorting{
    public static void main(String[] args){
        int[] arr = {64, 34, 25, 12, 22, 11, 90};

        for(int i=arr.length-1;i>0;i--){
            for(int j=0;j<i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        // Print the sorted array
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}