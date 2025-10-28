import java.util.Scanner;
public class HwOnePointOne {
    static void searchLocation() {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        if (a >= 100 && a < 200)
            System.out.println("서울");

        else if (a >= 200 && a < 300)
            System.out.println("부산");

        else if (a >= 300 && a < 400)
            System.out.println("대전");

        else if (a >= 400 && a < 500)
            System.out.println("광주");

        else if (a >= 500 && a < 600)
            System.out.println("강릉");

        else if (a >= 600 && a < 700)
            System.out.println("제주");

        else System.out.println("미정");
    }

    public static void main(String[]args){
        searchLocation();
    }
}
