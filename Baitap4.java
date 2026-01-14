package BAITAP;

import java.util.*;
import java.util.Scanner;

public class Baitap4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so thuc: ");
        double b = scanner.nextDouble();
        Random random = new Random();
        double c = random.nextDouble() * (100.0 - 1.0) + 1.0;
        System.out.println("So thuc ngau nhien la: " + c);
        if (b > c) {
            System.out.println("So thuc lon hon so ngau nhien");
        } else if (b < c) {
            System.out.println("So thuc be hon so ngau nhien");
        } else {
            System.out.println("So thuc bang so ngau nhien");
        }
    }
}
