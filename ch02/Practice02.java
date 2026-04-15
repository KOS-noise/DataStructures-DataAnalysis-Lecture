import java.util.Scanner;

public class Practice02 {

    static int number1;
    

    public static void main(String [] arg) {
        
        Scanner scan = new Scanner(System.in);

        System.out.print("2자리수 정수 입력(10~99)>>");

        number1 = scan.nextInt();

        int q = number1 / 10;
        int r = number1 % 10;
        


        if(q == r) {
            System.out.println("Yes! 10의 자리와 1의 자리가 같습니다.");
        }
        System.out.println("같지 않습니다");

    }
    
}