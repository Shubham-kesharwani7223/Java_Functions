import java.util.*;

public class print_name_fun {
    // function declaration
    public static void printMyName(String name) {
        System.out.println(name);
        return;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        String name = sc.next();

        // function call
        printMyName(name);

    }
}
