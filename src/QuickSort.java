import java.util.Arrays;

public class QuickSort {
    public void sort(int[] numeros, boolean pasos) {
        quickSort(numeros, 0, numeros.length - 1, pasos);
    }

    private void quickSort(int[] arr, int low, int high, boolean pasos) {
        if (low < high) {
            int pi = partition(arr, low, high, pasos);
            quickSort(arr, low, pi - 1, pasos);
            quickSort(arr, pi + 1, high, pasos);
        }
    }

    private int partition(int[] arr, int low, int high, boolean pasos) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        if (pasos) {
            System.out.println("Paso: " + Arrays.toString(arr));
        }

        return i + 1;
    }
}
