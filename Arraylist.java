// import java.util.ArrayList;
// public class Arraylist{
//     public static void main(String[] args) {
//         ArrayList<String> list = new ArrayList<String>();
//         list.add("Apple");
//         list.add("Banana");
//         list.add("Orange");
//         System.out.println("ArrayList: " + list);
//     }
// }
/*
Array:
    In arrays, the size of the array is fixed and cannot be changed once it is created. 
    It can hold a specific number of elements of the same data type. 
    Arrays are more efficient in terms of memory usage and performance when the size is known in advance.

ArrayList:
    ArrayList is a resizable array implementation in Java. 
    It can grow or shrink dynamically as elements are added or removed. 
    ArrayLists can hold objects of different types and provide more flexibility in terms of size and functionality.
*/

public class Arraylist{
    public static void main(String[] args) {

        int[] sales={100, 200, 300, 400, 500};
        int start=1;
        int end=3;
        int sum=0;
        for(int i=0;i<sales.length;i++){
            if(i>=start && i<=end){
                sum+=sales[i];
    }

    System.out.println("Sum of subarray: " + sum);
}

        
    }

}
    


