public class Rectangle {

    int x, y, width, height;

    public Rectangle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean isSquare() {
        return width == height;
    }

    public boolean contains(Rectangle r) {
        int x1 = this.x;
        int y1 = this.y;

        int x2 = this.x + width;
        int y2 = this.y + height;

        int rx1 = r.x;
        int ry1 = r.y;

        int rx2 = r.x + r.width;
        int ry2 = r.y + r.height;

    }

    public static void main(String [] aStrings) {
        Rectangle a = new Rectangle(3, 3, 6, 6);
    }
    
}
