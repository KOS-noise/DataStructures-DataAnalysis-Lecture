

import java.util.Scanner;

/*
 * 학기: 2025-2
 * 과목: 자바 프로그래밍
 * 과제: J1_2
 * 소속: IT융합자율학부
 * 이름: 심소담
 * 학번: 202314062
 */

public class J1_2 {
    public static void main(String[] args) {

        int tteokPrice = 2000;
        int kimPrice = 1000;
        int jjolPrice = 3000;

        Scanner no = new Scanner(System.in);

        System.out.println("**** 자바 분식입니다. 주문하면 금액을 알려드립니다. ****");

        System.out.print("떡볶이 몇 인분>>");
        int tteok = no.nextInt();

        System.out.print("김말이 몇 인분>>");
        int kim = no.nextInt();

        System.out.print("쫄면 몇 인분>>");
        int jjol = no.nextInt();

        int sum = tteok * tteokPrice + kim * kimPrice + jjol * jjolPrice;


        System.out.println("전체 금액은 " + sum + "원 입니다.");

        no.close();

    }
    
}
