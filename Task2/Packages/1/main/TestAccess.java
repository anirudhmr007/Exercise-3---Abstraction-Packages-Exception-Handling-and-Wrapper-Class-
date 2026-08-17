//URK23CS1274
package main;
import test.Foundation;

public class TestAccess {
    public static void main(String[] args) {
        Foundation foundation = new Foundation();
        
        // TRYING TO ACCESS THE VARIABLES:
        
        // System.out.println(foundation.var1); 
        // ERROR

        // System.out.println(foundation.var2); 
        // ERROR

        // System.out.println(foundation.var3); 
        // ERROR: 
        
        System.out.println(foundation.var4); 
        // SUCCESS
    }
}