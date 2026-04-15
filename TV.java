public class TV {


    //필드
    String company;
    int year;
    int inch;

    // 생성자 : 객체 생성 시 필드를 초기화
    public TV(String company, int year, int inch) {
        this.company = company;
        this.year = year;
        this.inch = inch;
    }

    public void show() {
        System.out.println(this.company + "에서 만든 " + this.year + "년형 " + this.inch + "인치 TV");

    }




    public static void main(String [] args) {
        TV myTv = new TV("LG", 2017, 32);
        myTv.show();
    }
    
}
