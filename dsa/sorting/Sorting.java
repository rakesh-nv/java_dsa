
package dsa.sorting;

public class Sorting {

    public static void main(String[] args) {

        int[] arr = { 5, 9, 2, 1, 0 };

        // bubbleSort(arr);
        // System.out.println();
        // selectionSort(arr);
        // quickSort(arr);
        // int[] arr2 = mergeSortedArray(arr, 0, arr.length - 1);
        // for (int i : arr2) {
        // System.out.print(i);
        // }
        insertionSort(arr);
    }

    public static void bubbleSort(int[] arr) {
        for (int j = 0; j < arr.length - 1; j++) {
            if (arr[j] < arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
        for (int i : arr) {
            System.out.print(i);
        }
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void quickSort(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        sort(arr, start, end);
        for (int i : arr) {
            System.out.print(i);
        }
    }

    public static void sort(int[] arr, int low, int high) {
        if (low > high) {
            return;
        }
        int start = low;
        int end = high;

        int mid = start + (end - start) / 2;
        int pivet = arr[mid];

        while (start <= end) {
            while (arr[start] < pivet) {
                start++;
            }
            while (arr[end] > pivet) {
                end--;
            }

            if (start <= end) {
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;
                start++;
                end--;
            }
        }
        sort(arr, low, end);
        sort(arr, start, high);
    }

    public static int[] mergeSortedArray(int[] arr, int s, int e) {

        if (s >= e) {
            return arr;
        }

        int mid = (s + e) / 2;

        mergeSortedArray(arr, s, mid); // left part
        mergeSortedArray(arr, mid + 1, e); // right part
        merge(arr, s, mid, e); // merge both
        return arr;
    }

    public static void merge(int[] arr, int s, int mid, int e) {

        int[] merger = new int[e - s + 1];

        int i1 = s;
        int i2 = mid + 1;
        int x = 0;

        while (i1 <= mid && i2 <= e) {
            if (arr[i1] <= arr[i2]) {
                merger[x] = arr[i1];
                x++;
                i1++;
            } else {
                merger[x] = arr[i2];
                x++;
                i2++;
            }
        }

        while (i1 <= mid) {
            merger[x] = arr[i1];
            x++;
            i1++;
        }

        while (i2 <= e) {
            merger[x] = arr[i2];
            x++;
            i2++;
        }

        for (int i = 0, j = s; i < merger.length; i++, j++) {
            arr[j] = merger[i];
        }
    }

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;

        }
        for (int i : arr) {
            System.out.println(i+" ");
        }
    }

}