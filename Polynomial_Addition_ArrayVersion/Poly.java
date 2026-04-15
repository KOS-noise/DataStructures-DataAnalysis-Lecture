// Poly.java (Array Version)

import java.util.*;

public class Poly {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("배열--------다항식 A를 입력하겠습니다. --------");
        Polynomial A = new Polynomial();

        // A 입력: 상수항(지수=0)까지 입력 후 종료
        while (true) {
            System.out.print("계수 지수 :");
            int coef = sc.nextInt();
            int expo = sc.nextInt();
            A.insertArray(coef, expo);
            if (expo == 0) break; // 상수항 받으면 종료
        }

        System.out.print("->A결과: ");
        A.print();

        System.out.println("--------다항식 B를 입력하겠습니다. --------");
        Polynomial B = new Polynomial();

        // B 입력: 상수항(지수=0)까지 입력 후 종료
        while (true) {
            System.out.print("계수 지수 :");
            int coef = sc.nextInt();
            int expo = sc.nextInt();
            B.insertArray(coef, expo);
            if (expo == 0) break; // 상수항 받으면 종료
        }

        System.out.print("->B결과: ");
        B.print();

        // 덧셈 C = A + B
        Polynomial C = new Polynomial();

        int startA = 0;
        int finishA = A.getSize() - 1;
        int startB = 0;
        int finishB = B.getSize() - 1;

        while (startA <= finishA && startB <= finishB) {
            // A의 지수가 B의 지수보다 큰 경우
            if (A.getExpo(startA) > B.getExpo(startB)) {
                C.insertArray(A.getCoef(startA), A.getExpo(startA));
                startA++;
            }
            // B의 지수가 A의 지수보다 큰 경우
            else if (A.getExpo(startA) < B.getExpo(startB)) {
                C.insertArray(B.getCoef(startB), B.getExpo(startB));
                startB++;
            }
            // A와 B의 지수가 같은 경우
            else {
                int sum = A.getCoef(startA) + B.getCoef(startB);
                if (sum != 0) { // 계수 합이 0이면 항 생략
                    C.insertArray(sum, A.getExpo(startA));
                }
                startA++;
                startB++;
            }
        }

        // 남은 항 복사 (주의: 각자 자신의 지수 사용!)
        for (; startA <= finishA; startA++) {
            C.insertArray(A.getCoef(startA), A.getExpo(startA));
        }

        for (; startB <= finishB; startB++) {
            C.insertArray(B.getCoef(startB), B.getExpo(startB));
        }

        // 상수항 합산
        C.lastCoef = A.lastCoef + B.lastCoef;

        System.out.print("->A+B결과: ");
        C.print();
    }
}
