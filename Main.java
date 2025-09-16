import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("This program computes the square of an Integer");
        System.out.println("Enter an integer: ");
        int n = sc.nextInt();
        int acc = 0;
        int odd = 1;
        for (int i = 0; i < n; i++) {
            acc += odd;
            odd += 2;
        }
    System.out.println("The square of " + n + " is " + acc + ".");
    }
}
