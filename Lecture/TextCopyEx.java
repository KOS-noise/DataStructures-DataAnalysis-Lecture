// 텍스트 파일 복사하기

import java.io.*;

public class TextCopyEx {
    public static void main(String[] args) {
        File src = new File("c:\\Windows\\system.ini");
        File dst = new File("c:\\Java\\system.txt");    
        int c;
        try {
            FileReader fr = new FileReader(src);
            FileWriter fw = new FileWriter(dst);

            while((c = fr.read()) != -1) {
                fw.write((char)c);
            }

            fr.close();
            fw.close();

            System.out.println(src.getPath() + "를 " + dst.getPath() + "로 복사");
        }
         catch (IOException e) {
            System.out.println("파일 복사 오류");
         }
        
    }
    
}
