import java.util.Scanner;

public class StringCase {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String:");
        String str = sc.nextLine();

        int upper = 0;
        int lower = 0;
        int other = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                upper++;
            }
            else if (ch >= 'a' && ch <= 'z') {
                lower++;
            }
            else {
                other++;
            }
        }

        System.out.println("Uppercase = " + upper);
        System.out.println("Lowercase = " + lower);
        System.out.println("Other Characters = " + other);
    }
}