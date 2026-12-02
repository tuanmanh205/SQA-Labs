package edu.sqa;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Issue #1: Phủ lệnh (statement coverage).
 * Một mảng chứa cả số chẵn dương và số không thỏa điều kiện sẽ chạy qua
 * mọi lệnh: khởi tạo sum, vòng for, điều kiện if, sum += n, return.
 */
class NumberUtilsStatementCoverageTest {

    @Test
    void coversAllStatements() {
        int[] data = {1, 2, 3, 4, -6, 8};
        assertEquals(14, NumberUtils.sumPositiveEvens(data));
    }
}
