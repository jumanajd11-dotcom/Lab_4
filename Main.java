import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int number;

        do {
            System.out.println("================Shape================");
            System.out.println("1- Circle Shape");
            System.out.println("2- Rectangle Shape");
            System.out.println("3- Triangle Shape");
            System.out.println("Enter number of Shape or zero to exit");
            number = input.nextInt();

            switch (number) {
                case 1:
                    System.out.println("================Circle================");
                    System.out.println("Enter number of radius:");
                    double radius = input.nextDouble();
                    if (radius < 0) {
                        System.out.println("Radius can't be negative");
                    } else {
                        Circle circle1 = new Circle(radius);
                        System.out.println("Radius " + circle1.getRadius());
                        System.out.println("Circle of Area " + circle1.calculateArea());
                        System.out.println("Circumference " + circle1.calculateCircumference());
                        System.out.println();
                    }
                    break;

                case 2:
                    System.out.println("================Rectangle================");

                    System.out.println("Enter number of height:");
                    double height = input.nextDouble();

                    System.out.println("Enter number of width:");
                    double width = input.nextDouble();

                    Rectangle rectangle1 = new Rectangle(height, width);
                    System.out.println("Height " + rectangle1.height);
                    System.out.println("width " + rectangle1.width);
                    System.out.println("Rectangle Area " + rectangle1.calculateArea());
                    System.out.println("perimeter " + rectangle1.calculateCircumference());

                    break;

                case 3:
                    System.out.println("================Triangle================");

                    System.out.println("Enter number of height:");
                    double heightT = input.nextDouble();

                    System.out.println("Enter number of base:");
                    double base = input.nextDouble();

                    Triangle triangle1 = new Triangle(heightT, base);
                    System.out.println("Height " + triangle1.height);
                    System.out.println("base " + triangle1.base);
                    System.out.println("Tringle Area " + triangle1.calculateArea());
                    System.out.println("perimeter " + triangle1.calculateCircumference());
                    System.out.println();
                    break;
                default:
                    System.out.println("invalid number.");
            }
        }
        while (number != 0);
        input.nextLine();
    }
}
