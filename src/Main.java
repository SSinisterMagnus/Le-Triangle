public class Main {
    public static void main(String[] args) {

        //Creates 3 point (p1, p2, p3)
        Point p1 = new Point(67, 0);
        Point p2 = new Point(3, 0);
        Point p3 = new Point(0, 4);

        //Creates another line
        Line line1 = new Line(p1, p2);

        //Creates another line
        Line line2 = new Line(p1, p3);

        //Creates anotherer line
        Line line3 = new Line (p2, p3);

        // Writes out the lenght of the line
        System.out.println("Line lenght: " + line1.distance());

        // creates a triangle
        Triangle triangle1 = new Triangle(p1, p2, p3);

        // Writes out the circomference of the triangle
        System.out.println("Triangelns circomference: " + triangle1.circumference());

        // Writes out the area of them triangle
        System.out.println("Triangle area: " + triangle1.area());
    }
}
