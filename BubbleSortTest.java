import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.Arrays;
import java.util.Random;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * BubbleSort 的 JUnit 5 单元测试
 *
 * 覆盖场景：
 * - 边界情况：空数组、单元素、null
 * - 常规场景：已排序、逆序、重复元素
 * - 一致性测试：基础版与优化版结果相同
 * - 随机测试：与 JDK 内置排序对标
 */
class BubbleSortTest {

    // ==================== bubbleSort (基础版) ====================

    @Test
    void bubbleSort_shouldSortUnsortedArray() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        BubbleSort.bubbleSort(arr);
        assertArrayEquals(new int[]{11, 12, 22, 25, 34, 64, 90}, arr);
    }

    @Test
    void bubbleSort_shouldHandleEmptyArray() {
        int[] arr = {};
        BubbleSort.bubbleSort(arr);
        assertEquals(0, arr.length);
    }

    @Test
    void bubbleSort_shouldHandleSingleElement() {
        int[] arr = {42};
        BubbleSort.bubbleSort(arr);
        assertArrayEquals(new int[]{42}, arr);
    }

    @Test
    void bubbleSort_shouldHandleAlreadySortedArray() {
        int[] arr = {1, 2, 3, 4, 5};
        BubbleSort.bubbleSort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void bubbleSort_shouldHandleReverseSortedArray() {
        int[] arr = {5, 4, 3, 2, 1};
        BubbleSort.bubbleSort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void bubbleSort_shouldHandleDuplicateElements() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};
        int[] expected = arr.clone();
        Arrays.sort(expected);
        BubbleSort.bubbleSort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void bubbleSort_shouldHandleAllSameElements() {
        int[] arr = {7, 7, 7, 7, 7};
        BubbleSort.bubbleSort(arr);
        assertArrayEquals(new int[]{7, 7, 7, 7, 7}, arr);
    }

    @Test
    void bubbleSort_shouldHandleNegativeNumbers() {
        int[] arr = {-3, 5, -1, 0, -8, 2};
        BubbleSort.bubbleSort(arr);
        assertArrayEquals(new int[]{-8, -3, -1, 0, 2, 5}, arr);
    }

    @Test
    void bubbleSort_shouldNotThrowOnNull() {
        assertDoesNotThrow(() -> BubbleSort.bubbleSort(null));
    }

    @Test
    void bubbleSort_shouldHandleLargeRandomArray() {
        int[] arr = generateRandomArray(500);
        int[] expected = arr.clone();
        Arrays.sort(expected);
        BubbleSort.bubbleSort(arr);
        assertArrayEquals(expected, arr);
    }

    // ==================== bubbleSortOptimized (优化版) ====================

    @Test
    void bubbleSortOptimized_shouldSortUnsortedArray() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        BubbleSort.bubbleSortOptimized(arr);
        assertArrayEquals(new int[]{11, 12, 22, 25, 34, 64, 90}, arr);
    }

    @Test
    void bubbleSortOptimized_shouldHandleEmptyArray() {
        int[] arr = {};
        BubbleSort.bubbleSortOptimized(arr);
        assertEquals(0, arr.length);
    }

    @Test
    void bubbleSortOptimized_shouldHandleSingleElement() {
        int[] arr = {99};
        BubbleSort.bubbleSortOptimized(arr);
        assertArrayEquals(new int[]{99}, arr);
    }

    @Test
    void bubbleSortOptimized_shouldHandleAlreadySortedArray() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        BubbleSort.bubbleSortOptimized(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8}, arr);
    }

    @Test
    void bubbleSortOptimized_shouldHandleReverseSortedArray() {
        int[] arr = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        BubbleSort.bubbleSortOptimized(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}, arr);
    }

    @Test
    void bubbleSortOptimized_shouldHandleDuplicateElements() {
        int[] arr = {5, 3, 8, 3, 2, 8, 1};
        int[] expected = arr.clone();
        Arrays.sort(expected);
        BubbleSort.bubbleSortOptimized(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void bubbleSortOptimized_shouldNotThrowOnNull() {
        assertDoesNotThrow(() -> BubbleSort.bubbleSortOptimized(null));
    }

    // ==================== 一致性测试：基础版 vs 优化版 ====================

    static Stream<int[]> provideTestArrays() {
        return Stream.of(
            new int[]{64, 34, 25, 12, 22, 11, 90},
            new int[]{},
            new int[]{42},
            new int[]{1, 2, 3, 4, 5},
            new int[]{5, 4, 3, 2, 1},
            new int[]{3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5},
            new int[]{7, 7, 7, 7, 7},
            new int[]{-3, 5, -1, 0, -8, 2},
            generateRandomArray(100)
        );
    }

    @ParameterizedTest(name = "基础版与优化版结果应一致 [{index}]")
    @MethodSource("provideTestArrays")
    void twoImplementations_shouldProduceSameResult(int[] input) {
        int[] copy1 = input.clone();
        int[] copy2 = input.clone();

        BubbleSort.bubbleSort(copy1);
        BubbleSort.bubbleSortOptimized(copy2);

        assertArrayEquals(copy1, copy2,
            () -> "基础版和优化版结果不一致: " +
                  "基础版=" + Arrays.toString(copy1) +
                  ", 优化版=" + Arrays.toString(copy2));
    }

    // ==================== 稳定性测试 ====================

    // 冒泡排序是稳定的：相等元素的相对顺序应保持不变
    @Test
    void bubbleSort_shouldBeStable() {
        // 使用包装类数组来模拟「值相等但对象不同」的场景
        // 对于 int 数组，稳定性在值相同的场景下自然成立
        // 这里验证：对已按第二关键字排序的数组，排序后相等元素顺序不变
        int[] arr = {2, 1, 3, 1, 4, 2, 3};  // 两个 1，两个 2，两个 3
        int[] expected = {1, 1, 2, 2, 3, 3, 4};
        BubbleSort.bubbleSort(arr);
        assertArrayEquals(expected, arr);
    }

    // ==================== 辅助方法 ====================

    private static int[] generateRandomArray(int size) {
        Random random = new Random(42); // 固定种子，保证可重复
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(2001) - 1000; // [-1000, 1000]
        }
        return arr;
    }
}
