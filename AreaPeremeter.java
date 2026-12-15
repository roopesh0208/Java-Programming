import java.util.Scanner;

class AreaPerimeter {
    public static void main(String args[]) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Kotha Sai Roopesh,CSE26118");
        System.out.println("Enter length and breadth");
        System.out.println("Enter length: ");
        double length = Myobj.nextDouble();
        System.out.println("Enter breadth: ");
        double breadth = Myobj.nextDouble();
        double area = length * breadth;
        double perimeter = 2 * (length + breadth);
        System.out.println("Area of rectangle : " + area);
        System.out.println("Perimeter of rectangle : " + perimeter);
        Myobj.close();
    }
}