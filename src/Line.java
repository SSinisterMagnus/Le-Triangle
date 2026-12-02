public class Line {
    private Point point1;
    private Point point2;

    Line(Point p1, Point p2) {
        this.point1 = p1;
        this.point2 = p2;
    }

    // i) Calcuates distance between points
    public double distance() {
        double xDistance = point2.getXValue() - point1.getXValue();
        double yDistance = point2.getYValue() - point1.getYValue();

        double xDistance2 = Math.pow(xDistance, 2);
        double yDistance2 = Math.pow(yDistance, 2);

        double bigD = Math.sqrt(xDistance2 + yDistance2);

        return bigD;
    }

    // ii) Förlänger linjen med en skalär
    public void extend(double scalar) {
        double xDistance = point2.getXValue() - point1.getXValue();
        double yDistance = point2.getYValue() - point1.getYValue();

        point2 = new Point(
                point1.getXValue() + xDistance * scalar,
                point1.getYValue() + yDistance * scalar
        );
    }

    // iii) controls if two lines are parallel
    public boolean isParallel(Line otherLine) {
        double xDistance1 = point2.getXValue() - point1.getXValue();
        double yDistance1 = point2.getYValue() - point1.getYValue();

        double xDistance2 = otherLine.point2.getXValue() - otherLine.point1.getXValue();
        double yDistance2 = otherLine.point2.getYValue() - otherLine.point1.getYValue();

        return xDistance1 * yDistance2 == yDistance1 * xDistance2;
    }
}
