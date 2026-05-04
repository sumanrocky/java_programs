import java.util.Scanner;
public class datatypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        System.out.println("You entered: " + num);

        System.out.print("Enter a double: ");
        double dnum = sc.nextDouble();
        System.out.println("You entered: " + dnum);

        System.out.print("Enter a boolean (true/false): ");
        boolean bool = sc.nextBoolean();
        System.out.println("You entered: " + bool);

        System.out.print("Enter a string: ");
        String str = sc.next();
        System.out.println("You entered: " + str);

        sc.close();
    }
}   