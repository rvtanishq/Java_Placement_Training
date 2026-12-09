
import java.util.*;

public class Main {

    //When we create a class, we can define constructors and methods inside it. A constructor is a special method that is called when an object of the class is created. It has the same name as the class and does not have a return type. A method is a block of code that performs a specific task and can be called using an object of the class.

    public Main() { // This is the default constructor of the Main class 
        System.out.println("This is the constructor of the Main class."); 
    }

    public Main(int x) { // This is a parameterized constructor of the Main class
        System.out.println("This is the parameterized constructor of the Main class with value: " + x); 
    }

    void someMethod() { // This is a method inside the Main class
        System.out.println("This is a method inside the Main class."); 
    }

    {
        System.out.println("This is an instance initializer block. It runs every time an object is created.");
    }

    static {
        System.out.println("This is a static initializer block. It runs only once when the class is loaded.");
    }

    public static void main(String[] args) {

        Main obj = new Main();// Create an instance of the Main class

        obj.someMethod();// Call the method using the instance

    }
}
