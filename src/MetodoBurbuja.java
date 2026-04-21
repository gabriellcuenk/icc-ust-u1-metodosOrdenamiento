public class MetodoBurbuja {

    int[] arreglo;

    // constructor vacio
    public MetodoBurbuja(int[] arreglo) {
        System.out.println("Se creo metodo burbuja");
        // 1ra FORMA
        // INSTANCIAR CON VALOR CREADO EN CONSTRUCTOR
        // this.arreglo = new int[]{10, 5, 8, 0, 7};
        // 2da FORMA
        this.arreglo = arreglo;

    }
    public void ordenarAscendente() {
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = i+1; j < arreglo.length; j++) {
                if (arreglo[j] < arreglo[i]) {
                    int aux = arreglo[i];
                    arreglo[i] = arreglo[j];
                    arreglo[j] = aux;
                }
            }
        }
    }
    public void imprimirArreglo() {
        for(int i = 0; i < arreglo.length; i++) {
            if(i < arreglo.length - 1) {
                System.out.print(arreglo[i] + ", ");
            } else {
                System.out.println(arreglo[i]);
            }
        }
    }
    public void ordenarDescendente() {
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = i+1; j < arreglo.length; j++) {
                if (arreglo[j] > arreglo[i]) {
                    int aux = arreglo[i];
                    arreglo[i] = arreglo[j];
                    arreglo[j] = aux;
                }
            }
        }
    }

}   
