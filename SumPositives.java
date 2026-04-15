import java.util.Scanner;
import java.util.Vector;

public class SumPositives {
    Vector<Integer> v = new Vector<Integer>();

    public void read() {
        Scanner scan = new Scanner(System.in);
        System.out.print("0이 입력될 때까지 정수 입력>>");

        while(true) {
            int n = scan.nextInt();

            if(n == 0) break;
            v.add(n);
        }

        public void showAll() {
            for(int i = 0; i < v.size(); i++) {
                if(v.get(i) < 0) {
                    v.set(i, 0);
                }
            } 
        
            }
        }
    }
    
}
