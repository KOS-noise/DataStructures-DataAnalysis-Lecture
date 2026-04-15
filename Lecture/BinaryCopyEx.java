import java.io.*;

//사진 복사하기
//강의자료 사진 파일 다운

public class BinaryCopyEx {
    public static void main(String[] args) {
        File src = new File("c:\\Java\\fig1.jpg");
        File dst = new File("c\\Java\\fig1_copied.jpg");
        int c;

        try {
            FileInputStream fi = new FileInputStream(src);
            FileOutputStream fo = new FileOutputStream(dst);

            while((c = fi.read(null)) != -1 ){
                fo.write((byte)c);
            }

            fi.close();
            fo.close();
            System.out.println(src.getPath() + "를 " + dst.getPath() + "로 복사 성공");

        }catch (IOException e) {
            System.out.println("파일 복사 오류");
        }
    }
}
