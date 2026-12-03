import java.util.Scanner;

class Velu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[10];

        System.out.println("Enter 5 values:");

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("10 Values are:");

        for(int i = 0; i < 10; i++) {
            System.out.println(a[i]);
        }
    }
}