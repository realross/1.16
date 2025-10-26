import java.util.Scanner;

class Program {


    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Введите t: ");
        int t = in.nextInt();
        System.out.print("Введите v: ");
        int v = in.nextInt();
        System.out.print("Введите x: ");
        int x = in.nextInt();
        System.out.print("Введите y: ");
        int y = in.nextInt();
        System.out.println("a)");
        System.out.println("5\u002010");
        System.out.println("7\u0020см");
        System.out.println("б)");
        System.out.printf("100\u0020%d \n", t);
        System.out.printf("1949\u0020%d \n", v);
        System.out.println("в)");
        System.out.printf("%d\u002025 \n", x);
        System.out.printf("%d\u0020%d \n", x, y);



        in.close();

    }
}