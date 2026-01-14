package BAITAP;

import java.util.Scanner;
import java.util.Random;

public class Baitap5 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int soNgauNhien = random.nextInt(10) + 1;
        System.out.println("So ngau nhien la: " + soNgauNhien);

        int soNhap;
        int dem = 0;

        while (true) {
            System.out.print("Nhap so nguyen (1 - 10): ");
            soNhap = scanner.nextInt();
            dem++;
            System.out.println("So lan nhap: " + dem);

            if (soNhap == soNgauNhien) {
                break;
            } else {
                System.out.println("Sai ");
            }
        }

        System.out.println("Da dung!");

    }
}
