import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter three edges (length in double): ");

        double edge1 = input.nextDouble();
        double edge2 = input.nextDouble();
        double edge3 = input.nextDouble();

        System.out.println(edge1 + " , " + edge2 + " , " + edge3);

        if (edge1 + edge2 > edge3 &&
            edge1 + edge3 > edge2 &&
            edge2 + edge3 > edge1) {

            System.out.println("The perimeter is " + (edge1 + edge2 + edge3));
        } else {
            System.out.println("Input is invalid");
        }
    }
}
