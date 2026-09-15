package lab9;

class MyPoint {
    double x,y;
    MyPoint() {
        x=0;
        y=0;
    }
    MyPoint(double x, double y) {
        this.x=x;
        this.y=y;
    }
    double distance(MyPoint p1) {
        double d1 = Math.pow((this.x - p1.x),2);
        double d2 = Math.pow((this.y - p1.y), 2);
        return Math.sqrt((d1+d2));
    }
}
public class Program5 {
    
}
