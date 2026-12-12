public class Hash{
    public static void main(String[] args){

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");

        System.out.println("HashMap: " + map);

        // Accessing values using keys
        String value = map.get(2);
        System.out.println("Value for key 2: " + value);

        int removedKey = 1;
        String removedValue = map.remove(removedKey);
        System.out.println("Removed key: " + removedKey + ", value: " + removedValue);
        System.out.println("HashMap after removal: " + map);




    }
}