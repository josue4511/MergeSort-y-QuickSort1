public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = {5, 10, 20, 2, 40, 33, 7, 22, 4, 39, 1};
        View view = new View();

        System.out.println("=== ORDEN ORIGINAL ===");
        view.printArray(numeros);

        
        System.out.println("\n--- MERGE SORT (con pasos) ---");
        int[] mergeArray = numeros.clone();
        MergeSort mergeSort = new MergeSort();
        mergeSort.sort(mergeArray, true);
        System.out.println("Resultado final:");
        view.printArray(mergeArray);

      
        System.out.println("\n--- QUICK SORT (sin pasos) ---");
        int[] quickArray = numeros.clone();
        QuickSort quickSort = new QuickSort();
        quickSort.sort(quickArray, false);
        System.out.println("Resultado final:");
        view.printArray(quickArray);
    }
}
