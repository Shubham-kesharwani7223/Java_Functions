import java.util.*;

public class sum_fun {
    public static int calulateSum(int a, int b) {
        int sum = a + b;
        return sum;
    }

    public void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of a and b : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = calulateSum(a, b);
        System.out.println("The sum of a and b : " + sum);

    }
}
