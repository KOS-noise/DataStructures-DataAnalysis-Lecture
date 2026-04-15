public class HanoiTower {
    static int count = 0; // 이동 횟수 카운트

    public static void move(int disk, char source, char dest, char aux) {
        if (disk == 1) {
            count++;
            System.out.println(count + " : " + disk + "이동 : from" + source + "to" + dest);

        } else {
            move(disk - 1, source, aux, dest);
            count++;
            System.out.println(count + " : " + disk + "이동 : from" + source + "to" + dest);
            move(disk - 1, aux, dest, source);
        }
    }

    public static void main(String[] args) {
        move(3, 'A', 'B', 'C');
        System.out.println("총 이동 횟수:" + count);
    }
}