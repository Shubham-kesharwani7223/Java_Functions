import java.util.*;

public class Even_Odd {
    public static void checkEvenOdd(int n) {
        if (n % 2 == 0) {
            System.out.print("Given number is even");
            return;
        } else {
            System.out.print("Given number is Odd");
            return;
        }

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();

        checkEvenOdd(n);

    }
}
