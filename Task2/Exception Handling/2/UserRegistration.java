//URK23CS1274
public class UserRegistration {
    
    public void registerUser(String username, String userCountry) throws InvalidCountryException {
        if (!userCountry.equalsIgnoreCase("India")) {
            throw new InvalidCountryException("User Outside India cannot be registered");
        } else {
            System.out.println("User registration done successfully");
        }
    }

    public static void main(String[] args) {
        UserRegistration registration = new UserRegistration();

        System.out.println("--- Example 1 ---");
        System.out.println("Input: Mickey, US");
        try {
            registration.registerUser("Mickey", "US");
        } catch (InvalidCountryException e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("\n--- Example 2 ---");
        System.out.println("Input: Mini, India");
        try {
            registration.registerUser("Mini", "India");
        } catch (InvalidCountryException e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}