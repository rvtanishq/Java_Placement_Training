import java.util.*;
public class vartypes{

int a = 10; // instance variable is invoked using object of the class
static int b = 20; // static variable is invoked using class name
    void m1(){
        int c = 30; // local variable is invoked inside the method
        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
        System.out.println("Value of c: " + c);
    }


    public static void main(String[] args) {
        vartypes obj = new vartypes(); // create an object of the class
        obj.m1(); // call the method using the object
        System.out.println("Value of b: " + vartypes.b); // access static variable using class name
    }
}