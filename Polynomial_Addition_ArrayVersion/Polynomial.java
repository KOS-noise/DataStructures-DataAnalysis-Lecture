// Polynomial.java (Array Version)
import java.util.ArrayList;

public class Polynomial {

    private ArrayList<Integer> coefArray = new ArrayList<Integer>();
    // 원본 파일의 이름을 유지하여 컴파일 오류 방지 (expoAraay)
    private ArrayList<Integer> expoAraay = new ArrayList<Integer>();
    int lastCoef = 0; // 상수항(지수 0)의 계수

    // 항 추가: 지수 0은 lastCoef에 누적, 그 외는 배열에 저장
    public void insertArray(int coef, int expo) {
        if (expo == 0) {
            lastCoef += coef;
        } else {
            coefArray.add(coef);
            expoAraay.add(expo);
        }
    }

    public int getCoef(int index) {
        return coefArray.get(index);
    }

    public int getExpo(int index) {
        return expoAraay.get(index);
    }

    public int getSize() {
        return coefArray.size();
    }

    // 출력: 계수 0 항은 출력하지 않음. 모든 항이 0이면 0 출력.
    public void print() {
        boolean printed = false;

        for (int i = 0; i < coefArray.size(); i++) {
            int coef = coefArray.get(i);
            int expo = expoAraay.get(i);
            if (coef == 0) continue; // 0 계수는 출력하지 않음

            if (printed) System.out.print(" + ");
            System.out.print(coef);
            if (expo != 0) System.out.print("X^" + expo);
            printed = true;
        }

        if (lastCoef != 0) {
            if (printed) System.out.print(" + ");
            System.out.print(lastCoef);
            printed = true;
        }

        if (!printed) {
            System.out.print("0");
        }
        System.out.println();
    }
}
