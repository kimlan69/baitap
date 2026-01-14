package BAITAP;

import java.util.Scanner;
import java.util.Random;

public class Baitap6 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int soNgauNhien = random.nextInt(100) + 1;

        int soDoan;

        while (true) {
            System.out.print("Nhap so: ");
            soDoan = scanner.nextInt();

            if (soDoan == soNgauNhien) {
                System.out.println("Chuc Mung: ");
                break;
            } else if (soDoan < soNgauNhien) {
                System.out.println("So nhap nho hon so doan");
            } else {
                System.out.println("So nhap lon hon so doan");
            }
        }

    }
}
