
/*
 * 학기: 2025-2
 * 과목: 자바 프로그래밍
 * 과제: J1_1
 * 소속: IT융합자율학부
 * 이름: 심소담
 * 학번: 202314062
 */

import java.util.Scanner;

public class J1_1 {
    public static void main(String[] args) {
        System.out.print("$1=1200원입니다. 달러를 입력하세요>>");
        Scanner galbi = new Scanner(System.in);

        int m = galbi.nextInt();
        System.out.println("$" + m + "는 " + 1200 * m + "원입니다");

        galbi.close();

    }
}