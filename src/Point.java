public class Point {
    private double xCoordinate;
    private double yCoordinate;

    Point(double x1, double y1) {
        this.xCoordinate = x1;
        this.yCoordinate = y1;
    }

    public double distance2ThePowerOf2x() {
        double xCoord2 = Math.pow(xCoordinate, 2);
        return xCoord2;
    }

    public double distance2ThePowerOf2y() {
        double yCoord2 = Math.pow(yCoordinate, 2);
        return yCoord2;
    }

    public double distance() {
        double xCoord2 = distance2ThePowerOf2x();
        double yCoord2 = distance2ThePowerOf2y();

        double bigD = Math.sqrt(xCoord2 + yCoord2);

        return bigD;
    }

    public void moveHorizontal(double distance) {
        xCoordinate = xCoordinate + distance;
    }

    public void moveVertical(double distance) {
        yCoordinate = yCoordinate + distance;
    }
    public double getXValue() { return this.xCoordinate;}
    public double getYValue() { return this.yCoordinate;}
}
