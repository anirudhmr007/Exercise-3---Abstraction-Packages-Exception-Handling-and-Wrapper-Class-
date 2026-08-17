import com.automobile.twowheeler.Hero;
import com.automobile.twowheeler.Honda;

public class Test {
    public static void main(String[] args) {
        // Testing the Hero class
        System.out.println("---- HERO VEHICLE DETAILS ----");
        Hero heroBike = new Hero("Splendor Plus", "TN-01-AB-1234", "Ravi Kumar", 65);
        System.out.println("Model Name: " + heroBike.getModelName());
        System.out.println("Registration Number: " + heroBike.getRegistrationNumber());
        System.out.println("Owner Name: " + heroBike.getOwnerName());
        System.out.println("Current Speed: " + heroBike.getSpeed() + " km/h");
        heroBike.radio();

        System.out.println("\n---- HONDA VEHICLE DETAILS ----");
        
        // Testing the Honda class
        Honda hondaBike = new Honda("Activa 6G", "TN-02-CD-5678", "Priya Sharma", 55);
        System.out.println("Model Name: " + hondaBike.getModelName());
        System.out.println("Registration Number: " + hondaBike.getRegistrationNumber());
        System.out.println("Owner Name: " + hondaBike.getOwnerName());
        System.out.println("Current Speed: " + hondaBike.getSpeed() + " km/h");
        hondaBike.cdplayer();
    }
}