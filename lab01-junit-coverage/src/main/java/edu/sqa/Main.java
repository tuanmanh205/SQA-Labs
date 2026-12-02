package edu.sqa;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, -6, 8};
        System.out.println("Mảng: " + Arrays.toString(data));
        System.out.println("Tổng các số chẵn dương: " + NumberUtils.sumPositiveEvens(data));
    }
}
