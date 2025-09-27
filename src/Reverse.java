
import java.util.Scanner; // Corrected import statement

public class Reverse { // Removed parentheses from the class definition
    public static void main(String[] args) {
        String line;
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a line, and we will reverse it: \n");
        line = keyboard.nextLine(); // Changed 'Next' to 'nextLine' to capture the full input

        Reverse r = new Reverse();
        System.out.println("Reversed line is: " + r.fn_reverse(line)); // Fixed capitalization and wording
    }

    public String fn_reverse(String input) { // Fixed 'string' to 'String' (Java is case-sensitive)
        String rev = "";
        for (int i = input.length() - 1; i >= 0; i--) { // Fixed loop logic
            rev += input.charAt(i); // Fixed 'CharAt' to 'charAt'
        }
        return rev;
    }
}