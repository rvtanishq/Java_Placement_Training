public class Arrays{
    public static void main(String[] args){

        int[] arr={1,2,3,4,5};
        System.out.println("Elements of array: ");
        for(int c=0;c<arr.length;c++){
            System.out.println(arr[c]);
        }
//Subarray means a contiguous part of an array. For example, if we have an array [1, 2, 3], then [2, 3] is a subarray of the original array.

        int[] arr2={1,2,3};

        for(int i=0;i<arr2.length;i++){
            for(int j=i;j<arr2.length;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(arr2[k]+" ");
                }
                System.out.println();
            }
        }
    }
}
