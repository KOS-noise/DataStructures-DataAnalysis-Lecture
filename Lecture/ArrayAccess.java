import java.util.Scanner;

public class ArrayAccess {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("정수 5개 입력하세요>> ");

        int intArray[] = new int[5];

        for (int i = 0; i < intArray.length; i++) {

            intArray[i] = scanner.nextInt();

        }

        int max = intArray[0];

        int sum = 0;

        int min = intArray[0];

        double avg;

        System.out.print("배열의 원소는 ");

        for (int i = 0; i < intArray.length; i++) {

            System.out.print(+intArray[i] + " ");

        }

        for (int i = 0; i < intArray.length; i++) {

            sum += intArray[i];

            if (intArray[i] > max)
                max = intArray[i];

            if (intArray[i] < min)
                min = intArray[i];

        }

        avg = (double) sum / intArray.length;

        System.out.println("가장 큰 수:" + max);

        System.out.println("가장 작은 수:" + min);

        System.out.println("평균은" + avg + "입니다.");

        scanner.close();

    }

}
