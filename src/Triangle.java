
public class Triangle {
    private Point point1;
    private Point point2;
    private Point point3;

    // constructor
    Triangle(Point p1, Point p2, Point p3) {
        this.point1 = p1;
        this.point2 = p2;
        this.point3 = p3;
    }
    public Triangle() {
        this.point1 = new Point(0, 0);
        this.point2 = new Point(1, 1);
        this.point3 = new Point(2, 0);
    }

    // i) Calculates triangle circumference
    public double circumference() {
        Line line1 = new Line(point1, point2);
        Line line2 = new Line(point2, point3);
        Line line3 = new Line(point3, point1);

        double side1 = line1.distance();
        double side2 = line2.distance();
        double side3 = line3.distance();

        double perimeter = side1 + side2 + side3;

        return perimeter;
    }

    // ii) Fetches triangles three points
    public Point getPoint1() {
        return point1;
    }

    public Point getPoint2() {
        return point2;
    }

    public Point getPoint3() {
        return point3;
    }

    // Changes triangles three points
    public void setPoint1(Point p1) {
        this.point1 = p1;
    }

    public void setPoint2(Point p2) {
        this.point2 = p2;
    }

    public void setPoint3(Point p3) {
        this.point3 = p3;
    }

    // iii) Calculates triangles area
    public double area() {
        double side1 = new Line(point1, point2).distance();
        double side2 = new Line(point2, point3).distance();
        double side3 = new Line(point3, point1).distance();

        double s = (side1 + side2 + side3) / 2;

        double triangleArea = Math.sqrt(
                s * (s - side1) * (s - side2) * (s - side3)
        );

        return triangleArea;
    }

    public double getXCoordinate(int point) {
        if (point == 1) {
            return this.point1.getXValue();
        }
        if (point == 2) {
            return this.point2.getXValue();
        }
        if (point == 3) {
            return this.point3.getXValue();


        }
        return 0;
    }
}
