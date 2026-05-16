public class Main {

    /**
     * Suma recursiva de los elementos del arreglo
     * @param arr arreglo de enteros
     * @param indice índice actual
     * @return suma de los elementos desde el índice hasta el final
     */
    public static int sumarRecursivo(int[] arr, int indice) {
        // Caso base: si hemos llegado al final del arreglo
        if (indice == arr.length - 1) {
            return arr[indice];
        }
        // Caso recursivo: suma el elemento actual + suma del resto
        return arr[indice] + sumarRecursivo(arr, indice + 1);
    }

    /**
     * Calcula el promedio de los elementos del arreglo
     * @param arr arreglo de enteros
     * @return promedio como double
     */
    public static double promedio(int[] arr) {
        if (arr.length == 0) {
            return 0.0;
        }
        int suma = sumarRecursivo(arr, 0);
        return (double) suma / arr.length;
    }

    public static void main(String[] args) {
        // Arreglo de 6 notas para prueba
        int[] notas = {85, 90, 78, 92, 88, 95};

        System.out.println("=== Promedio Recursivo ===");
        System.out.println("Notas: ");
        for (int i = 0; i < notas.length; i++) {
            System.out.print(notas[i]);
            if (i < notas.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        // Calcular suma recursivamente
        int suma = sumarRecursivo(notas, 0);
        System.out.println("Suma total: " + suma);

        // Calcular promedio
        double prom = promedio(notas);
        System.out.println("Promedio: " + prom);
        System.out.printf("Promedio (redondeado): %.2f%n", prom);
    }
}

