import java.util.*;

public class table {
    public static void printTable(int n) {
        int i, table = 1;

        for (i = 1; i <= 10; i++) {
            table = n * i;
            System.out.println(n + " x " + i + " = " + table);
        }

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of x : ");
        int x = sc.nextInt();

        printTable(x);

    }
}