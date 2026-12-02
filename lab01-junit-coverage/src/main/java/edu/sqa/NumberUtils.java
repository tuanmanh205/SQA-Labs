package edu.sqa;

public class NumberUtils {

    /**
     * Tính tổng các số chẵn dương trong mảng.
     * - Có 1 vòng lặp (for) duyệt qua từng phần tử.
     * - Có 1 lệnh rẽ nhánh (if) kiểm tra số chẵn dương.
     */
    public static int sumPositiveEvens(int[] numbers) {
        int sum = 0;
        for (int n : numbers) {
            if (n > 0 && n % 2 == 0) {
                sum += n;
            }
        }
        return sum;
    }
}
