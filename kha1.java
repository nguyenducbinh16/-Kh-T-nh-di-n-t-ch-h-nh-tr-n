import java.util.Scanner;

public class kha1 {
    public static void main(String[] args) {
        System.out.println("nhập bán kính n:");
        Scanner sc = new Scanner(System.in);
        double radius = sc.nextDouble();
        double area = Math.PI * radius * radius;
        System.out.println("diện tích hình tròn:" +area);
    }
}