import java.util.*;

public class factorial {
    public static void printFact(int n) {
        int i, fact = 1;

        // With the condition of negative number
        if (n < 0) {
            System.out.println("Invalid Number");
            return;
        }
        for (i = 1; i <= n; i++) {
            fact = fact * i;
        }
        System.out.print("The factorial of " + n + " is : " + fact);
        return;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();

        printFact(n);
    }
}
