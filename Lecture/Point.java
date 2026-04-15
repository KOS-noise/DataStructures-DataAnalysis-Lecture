//PointEx와 같은 패키지 내에 포함

public class Point {

    //필드
    private int x;
    private int y;

    //생성자
    public Point() {   }

    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }

    //게터와 세터

    public int getX() {return this.x;}
    public int getY() {return this.y;}
    public void setX(int x) {this.x = x;}
    public void setY(int y) {this.y = y;}


    //toString() 오버라이딩

    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";    //(x,y)
    }
    
}
