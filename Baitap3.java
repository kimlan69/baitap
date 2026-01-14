package BAITAP;

import java.util.*;

public class Baitap3 {

    public static void main(String[] args) {
        Random random = new Random();
        int n = random.nextInt(80 - 3 + 1) + 3;
        System.out.println("So nguyen la: " + n);
        if (n % 2 == 0) {
            System.out.print("La so chan ");
        } else {
            System.out.print("La so le ");
        }
    }
}
