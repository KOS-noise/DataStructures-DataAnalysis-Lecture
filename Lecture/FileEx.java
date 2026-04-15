import java.io.*;

public class FileEx {
    public static void main(String[] args) {
        File f = new File("c:\\Windows\\System.ini");

        System.out.println(f.isFile());
        System.out.println(f.isDirectory());

        System.out.println(f.getName());
        System.out.println(f.getParent());
        System.out.println(f.getPath());
    }
    
}
