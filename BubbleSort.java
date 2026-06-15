/**
 * 冒泡排序（Bubble Sort）实现
 *
 * 时间复杂度：O(n²)
 * 空间复杂度：O(1)
 * 稳定性：稳定排序
 */
public class BubbleSort {

    /**
     * 冒泡排序 —— 基础版
     * 每一轮将最大的元素"冒泡"到数组末尾
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    /**
     * 冒泡排序 —— 优化版
     * 如果某一轮没有发生交换，说明数组已经有序，可以提前结束
     */
    public static void bubbleSortOptimized(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            // 本轮无交换，已有序，提前退出
            if (!swapped) {
                break;
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    /**
     * 测试入口
     */
    public static void main(String[] args) {
        int[] arr1 = {64, 34, 25, 12, 22, 11, 90};
        int[] arr2 = arr1.clone();

        System.out.println("排序前：");
        printArray(arr1);

        // 基础版
        bubbleSort(arr1);
        System.out.println("基础版排序后：");
        printArray(arr1);

        // 优化版
        bubbleSortOptimized(arr2);
        System.out.println("优化版排序后：");
        printArray(arr2);

        // 边界测试
        System.out.println("\n边界测试：");

        int[] empty = {};
        bubbleSort(empty);
        System.out.print("空数组：");
        printArray(empty);

        int[] single = {1};
        bubbleSort(single);
        System.out.print("单元素：");
        printArray(single);

        int[] sorted = {1, 2, 3, 4, 5};
        bubbleSortOptimized(sorted);
        System.out.print("已有序（提前退出）：");
        printArray(sorted);
    }

    private static void printArray(int[] arr) {
        if (arr.length == 0) {
            System.out.println("[]");
            return;
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        System.out.println(sb);
    }
}
