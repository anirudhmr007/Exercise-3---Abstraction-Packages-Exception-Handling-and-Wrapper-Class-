//URK23CS1274
package live;

import music.Playable;
import music.string.Veena;
import music.wind.Saxophone;

public class Test {
    public static void main(String[] args) {
        // a. Create an instance of Veena and call play() method
        System.out.println("--- Instantiating Veena ---");
        Veena veena = new Veena();
        veena.play();
        
        // b. Create an instance of Saxophone and call play() method
        System.out.println("\n--- Instantiating Saxophone ---");
        Saxophone saxophone = new Saxophone();
        saxophone.play();
        
        // c. Place the above instances in a variable of type Playable and then call play()
        System.out.println("\n--- Using Playable reference variable ---");
        Playable playable;
        
        // Assigning Veena instance to Playable reference
        playable = veena;
        playable.play();
        
        // Assigning Saxophone instance to Playable reference
        playable = saxophone;
        playable.play();
    }
}