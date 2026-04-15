import java.io.*;

//사진 복사하기
//강의자료 사진 파일 다운
// 이 코드는 바이트 단위로 복사했을 떄 너무 느려서, 블록 단위로 복사하기

// 기말 시험 범위: 4장 끝 ~ 8장까지.
//그리고.. 8장에서 time 관련된 내용은 제외한다.

public class BinaryBinary {
    public static void main(String[] args) {
        File src = new File("c:\\Java\\fig1.jpg");
        File dst = new File("c\\Java\\fig1_copied.jpg");
        int c;

        try {
            FileInputStream fi = new FileInputStream(src);
            FileOutputStream fo = new FileOutputStream(dst);

            //바이트 배열을 만듦
            byte[] buf = new byte[1024*10]; //10KB 단위로 복사

            while(true ){
                int n = fi.read(buf);
                fo.write(buf, 0, n);

                if (n < buf.length)
                    break;

            }

            fi.close();
            fo.close();
            System.out.println(src.getPath() + "를 " + dst.getPath() + "로 복사 성공");

        }catch (IOException e) {
            System.out.println("파일 복사 오류");
        }
    }
}

