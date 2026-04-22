public class App {
    public static void main(String[] args) throws Exception {
        metodoBurbuja();
        metodoBurbujaAvanzado();
        runSeleccion();
    }

    public static void metodoBurbuja() {
        System.out.println("Metodo de ordenamiento burbuja");
        int[] arreglo = new int[]{10, -5, 0, 2, 7};
        MetodoBurbuja metodoBurbuja = new MetodoBurbuja(arreglo);
        metodoBurbuja.imprimirArreglo();
        metodoBurbuja.ordenarAscendente();
        metodoBurbuja.imprimirArreglo();
        metodoBurbuja.ordenarDescendente();
        metodoBurbuja.imprimirArreglo();
    }

    public static void metodoBurbujaAvanzado() {
        System.out.println("Metodo de ordenamiento burbuja");
        int[] arreglo = new int[] {50,5,20,30,0,-10,15};

        MetodoBurbujaAvanzado mBurbujaAvanzado = new MetodoBurbujaAvanzado(arreglo);
        mBurbujaAvanzado.imprimirArreglo();
        mBurbujaAvanzado.sort(true);
        mBurbujaAvanzado.imprimirArreglo();
        mBurbujaAvanzado.sort(false);
        mBurbujaAvanzado.imprimirArreglo();

    }

    public static void runSeleccion(){
         // INSTANCIAR CLASE SELECCION
       MetodoSeleccion mSeleccion = new MetodoSeleccion();
       int[] arr = new int [] {1, 10, 7, 9, 0, 1, 3,4};
        
       mSeleccion.imprimirArreglo(arr);
       mSeleccion.sort(arr);
       mSeleccion.imprimirArreglo(arr);
       mSeleccion.sortDes(arr);
       mSeleccion.imprimirArreglo(arr);
    }
}
