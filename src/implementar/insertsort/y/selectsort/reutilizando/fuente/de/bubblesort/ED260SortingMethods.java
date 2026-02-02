package implementar.insertsort.y.selectsort.reutilizando.fuente.de.bubblesort;

public class ED260SortingMethods {

    public static void main(String[] args) {
        // Pruebas
        int[] arr1 = {5, 3, 8, 4, 2};
        int[] arr2 = {5, 3, 8, 4, 2};
        int[] arr3 = {5, 3, 8, 4, 2};

        System.out.println("--- Prueba BubbleSort ---");
        mostrar(arr1);
        bubbleSort(arr1);
        mostrar(arr1);

        System.out.println("\n--- Prueba SelectionSort ---");
        mostrar(arr2);
        selectionSort(arr2);
        mostrar(arr2);

        System.out.println("\n--- Prueba InsertionSort ---");
        mostrar(arr3);
        insertionSort(arr3);
        mostrar(arr3);
    }

    // Método Burbuja (Optimizado)
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            boolean intercambio = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int aux = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = aux;
                    intercambio = true;
                }
            }
            if (!intercambio) break;
        }
    }

    // Método Selección
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[indiceMinimo]) {
                    indiceMinimo = j;
                }
            }
            // Intercambio
            int aux = arr[indiceMinimo];
            arr[indiceMinimo] = arr[i];
            arr[i] = aux;
        }
    }

    // Método Inserción
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int valorActual = arr[i];
            int j = i - 1;
            // Desplazar elementos mayores a la derecha
            while (j >= 0 && arr[j] > valorActual) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = valorActual;
        }
    }

    public static void mostrar(int[] arr) {
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}