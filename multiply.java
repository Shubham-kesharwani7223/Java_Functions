import java.util.*;

public class multiply {
    public static int calulateProduct(int a, int b) {
        int product = a * b;
        return product;
    }

    public void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of a and b : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int product = calulateProduct(a, b);
        System.out.println("The product of 2 numbers : " + product);

    }
}