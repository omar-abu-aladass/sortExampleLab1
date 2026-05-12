import java.util.Arrays;

public class SortExample {

    public static void main(String[] args) {
        // define arrays
        Integer[] array1 = {12, 13, 24, 10, 3, 6, 90, 70};
        int[] array2 = {2, 6, 3, 5, 1};

        // sort array1 using quickSort
        quickSort(array1, 0, array1.length - 1);
        System.out.println("QuickSort result: " + Arrays.toString(array1));

        // sort array2 using mergeSort
        mergeSort(array2, array2.length);
        System.out.println("MergeSort result: " + Arrays.toString(array2));
    }

    // quickSort method
    public static void quickSort(Integer[] arr, int low, int high) {
        if (arr == null || arr.length == 0) return;
        if (low >= high) return;

        int middle = low + (high - low) / 2;
        int pivot = arr[middle];

        int i = low, j = high;
        while (i <= j) {
            while (arr[i] < pivot) i++;
            while (arr[j] > pivot) j--;

            if (i <= j) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }
        if (low < j) quickSort(arr, low, j);
        if (high > i) quickSort(arr, i, high);
    }

    // swap method
    public static void swap(Integer[] array, int x, int y) {
        int temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }

    // mergeSort method
    public static void mergeSort(int[] a, int n) {
        if (n < 2) return;

        int mid = n / 2;
        int[] left = new int[mid];
        int[] right = new int[n - mid];

        for (int i = 0; i < mid; i++) left[i] = a[i];
        for (int i = mid; i < n; i++) right[i - mid] = a[i];

        mergeSort(left, mid);
        mergeSort(right, n - mid);
        merge(a, left, right, mid, n - mid);
    }

    // merge method
    public static void merge(int[] a, int[] left, int[] right, int lSize, int rSize) {
        int i = 0, j = 0, k = 0;
        while (i < lSize && j < rSize) {
            if (left[i] <= right[j]) a[k++] = left[i++];
            else a[k++] = right[j++];
        }
        while (i < lSize) a[k++] = left[i++];
        while (j < rSize) a[k++] = right[j++];
    }
}