public class overlapping{
    public static void main(String[] args){

        int[] a={64, 34, 25, 12, 22, 11, 90};
        int []b={34,44,23,12,45,67,89};
        if(a[1]>=b[0] && b[1]>=a[0]){
            int start=Math.min(a[0],b[0]);
            int end=Math.max(a[1],b[1]);
            System.out.println("Merged Interval: ["+start+","+end+"]");

        }
        else{
            System.out.println("Intervals do not overlap");
        }

    }
}