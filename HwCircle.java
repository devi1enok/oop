import java.util.Scanner;

public class HwCircle {
    static void isinTheCircle(){
        Scanner s = new Scanner(System.in);

        System.out.print("원의 중심과 반지름 입력: ");

        double x0 = s.nextDouble();
        double y0 = s.nextDouble();
        double r = s.nextDouble();
        System.out.print("점 입력: ");
        double x = s.nextDouble();;
        double y = s.nextDouble();;

        if((x - x0) * (x - x0) + (y - y0) * (y - y0) <= r * r)
            System.out.println("점 (" + x + " " + y + ")는 원 안에 있다.");
        else System.out.println("점 (" + x + " " + y + ")는 원 안에 없다.");
    }

    public static void main(String[] args) {
        isinTheCircle();
    }
}
