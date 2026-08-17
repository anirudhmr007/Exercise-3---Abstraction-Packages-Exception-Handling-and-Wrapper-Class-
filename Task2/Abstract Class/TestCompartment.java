//URK23CS1274
package trainproject;
import java.util.Random;
abstract class Compartment {
 public abstract String notice();
}
class FirstClass extends Compartment {
 @Override
 public String notice() {
     return "Notice: This is a First Class compartment. Please keep your tickets handy.";
 }
}
class Ladies extends Compartment {
 @Override
 public String notice() {
     return "Notice: This compartment is reserved for Ladies only.";
 }
}
class General extends Compartment {
 @Override
 public String notice() {
     return "Notice: This is a General compartment. Unreserved tickets are permitted.";
 }
}
class Luggage extends Compartment {
 @Override
 public String notice() {
     return "Notice: This compartment is for Luggage and heavy cargo only. No passengers allowed.";
 }
}
public class TestCompartment {
 public static void main(String[] args) {
     Compartment[] train = new Compartment[10];    
     Random rand = new Random();
     for (int i = 0; i < train.length; i++) {
         int randomType = rand.nextInt(4) + 1;          
         switch (randomType) {
             case 1:
                 train[i] = new FirstClass();
                 break;
             case 2:
                 train[i] = new Ladies();
                 break;
             case 3:
                 train[i] = new General();
                 break;
             case 4:
                 train[i] = new Luggage();
                 break;
         }
     }
     System.out.println("--- Train Compartment Manifest ---");
     for (int i = 0; i < train.length; i++) {
         System.out.println("Coach " + (i + 1) + ": " + train[i].notice());
     }
 }
}
