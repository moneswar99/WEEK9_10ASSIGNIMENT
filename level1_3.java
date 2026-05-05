public class level1_3 {

    // a. Method to generate NullPointerException
    public static void generateException() {
        String text = null;

        // This will throw NullPointerException
        System.out.println(text.length());
    }

    // e. Method to handle NullPointerException using try-catch
    public static void handleException() {
        String text = null;

        try {
            // This will throw exception
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Exception caught: " + e);
            System.out.println("Cannot perform operation on a null object.");
        }
    }

    public static void main(String[] args) {

        // b. First call method to generate exception
        System.out.println("Generating Exception:");
        try {
            generateException();
        } catch (NullPointerException e) {
            System.out.println("Exception handled in main: " + e);
        }

        // Then call method to handle exception internally
        System.out.println("\nHandling Exception using try-catch method:");
        handleException();
    }
}