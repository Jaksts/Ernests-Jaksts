import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        var sc = new Scanner(System.in);

        System.out.println("251RDB246 Ernests Jaksts");
        System.out.println("15. variants");

        double x, y;

        System.out.print("x=");
        x = sc.nextDouble();

        System.out.print("y=");
        y = sc.nextDouble();

        boolean inSquare = (x >= 2 && x <= 4 && y >= 4 && y <= 6);
        boolean inTriangle = (x >= 2 && x <= 4 && y >= 4 && y <= (-x + 8));
        boolean inCircle = (Math.pow(x - 6, 2) + Math.pow(y - 5, 2) <= 4);

        System.out.print("result: ");
        if (inSquare || inTriangle || inCircle) {
            System.out.println("grey");
        } else {
            System.out.println("white");
        }

        sc.close();
    }
}
