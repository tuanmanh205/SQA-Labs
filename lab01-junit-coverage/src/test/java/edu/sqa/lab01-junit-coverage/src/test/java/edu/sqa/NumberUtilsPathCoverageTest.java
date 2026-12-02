package edu.sqa;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Issue #2: Phủ đường đi (path coverage).
 * Quy ước: T = điều kiện if đúng (cộng vào sum), F = điều kiện if sai.
 * Xét số lần lặp 0, 1, 2 (vòng lặp được giới hạn tối đa 2 lần lặp).
 */
class NumberUtilsPathCoverageTest {

    // Đường 1: không lặp lần nào
    @Test
    void path_noIteration() {
        assertEquals(0, NumberUtils.sumPositiveEvens(new int[] {}));
    }

    // Đường 2: lặp 1 lần, if sai (số lẻ)
    @Test
    void path_oneIteration_F() {
        assertEquals(0, NumberUtils.sumPositiveEvens(new int[] {3}));
    }

    // Đường 3: lặp 1 lần, if đúng (chẵn dương)
    @Test
    void path_oneIteration_T() {
        assertEquals(4, NumberUtils.sumPositiveEvens(new int[] {4}));
    }

    // Đường 4: lặp 2 lần, T rồi T
    @Test
    void path_twoIterations_TT() {
        assertEquals(6, NumberUtils.sumPositiveEvens(new int[] {2, 4}));
    }

    // Đường 5: lặp 2 lần, T rồi F
    @Test
    void path_twoIterations_TF() {
        assertEquals(2, NumberUtils.sumPositiveEvens(new int[] {2, 3}));
    }

    // Đường 6: lặp 2 lần, F rồi T
    @Test
    void path_twoIterations_FT() {
        assertEquals(2, NumberUtils.sumPositiveEvens(new int[] {-5, 2}));
    }

    // Đường 7: lặp 2 lần, F rồi F (số chẵn âm và số lẻ)
    @Test
    void path_twoIterations_FF() {
        assertEquals(0, NumberUtils.sumPositiveEvens(new int[] {-4, 7}));
    }
}
