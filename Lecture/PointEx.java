import java.util.Vector;

public class PointEx {
    public static void main(String[] aStrings) {
        Vector<Point> v = new Vector<>();

        Point p1 = new Point(2,3);
        Point p2 = new Point(5, 20);
         Point p3 = new Point(50, -4);


         v.add(p1);
         v.add(p2);
         v.add(p3);

         for (Point p : v) {
            System.out.println(p); 
         }
    }
    
}
