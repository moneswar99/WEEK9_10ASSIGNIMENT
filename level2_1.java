import java.util.Scanner;

public class level2_1 {

    // b. Method to find length using charAt()
    public static int findLength(String str) {
        int count = 0;

        try {
            while (true) {
                str.charAt(count); // access character
                count++;
            }
        } catch (Exception e) {
            // Exception occurs when index goes out of bounds
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // a. Take input
        System.out.print("Enter a string: ");
        String text = sc.next();

        // c. Call both methods
        int customLength = findLength(text);
        int actualLength = text.length();

        // Display result
        System.out.println("Length using charAt(): " + customLength);
        System.out.println("Length using length(): " + actualLength);

        sc.close();
    }
}