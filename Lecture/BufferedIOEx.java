import java.io.*;
import java.util.Scanner;

public class BufferedIOEx {
    //test2.txt 파일을 읽어주기 위해 FileReader 실행 >> c라는 변수에 저장
    //system.out이 모니터랑 연결되어 있는 객체 > BufferedOutputStream 객체


    public static void main(String[] args) {
        File file =  new File("c:\\Java\\test2.txt");
        FileReader fr = null;
        BufferedOutputStream bout = null;
        int c;

        try {
            fr = new FileReader(file);
            bout = new BufferedOutputStream(System.out, 5);

            while((c = fr.read()) != -1) {
                bout.write(c);

            }
            Scanner scan = new Scanner(System.in);
            bout.flush(); //버퍼를 비우는? 
            fr.close();
            bout.close();
            //scanner.close();

        }
        catch (IOException e) {
            System.out.println("입출력 오류");
        }
    }
}


//File 클래스
/*
    java.io.File
    파일 속성 정보 제공
    파일 관리 작업 지원

    ppt 오류있음 filenames.length가 아니라 subfiles.length
*/
