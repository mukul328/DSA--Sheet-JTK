package Sorting;

public class MergeSort {

    static void divide(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        divide(arr, start, mid);
        divide(arr, mid + 1, end);

        merge(arr, start, mid, end);
    }

    static void merge(int[] arr, int start, int mid, int end) {
        int[] merged = new int[end - start + 1];

        int leftIdx = start;
        int rightIdx = mid + 1;
        int x = 0;

        while (leftIdx <= mid && rightIdx <= end) {
            if (arr[leftIdx] <= arr[rightIdx]) {
                merged[x] = arr[leftIdx];
                x++;
                leftIdx++;
            } else {
                merged[x] = arr[rightIdx];
                x++;
                rightIdx++;
            }
        }

        while (leftIdx <= mid) {
            merged[x] = arr[leftIdx];
            x++;
            leftIdx++;
        }

        while (rightIdx <= end) {
            merged[x] = arr[rightIdx];
            x++;
            rightIdx++;
        }

        for (int i = 0; i < merged.length; i++) {
            arr[start + i] = merged[i];
        }
    }

    static void display(int[] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = new int[]{3, 1, 4, 6, 3, 2, 0};

        display(arr);
        divide(arr, 0, arr.length - 1);
        display(arr); // Output: 0 1 2 3 3 4 6
    }
}
