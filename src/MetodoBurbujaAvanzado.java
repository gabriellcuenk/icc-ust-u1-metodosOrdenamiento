public class MetodoBurbujaAvanzado {
    int[] arreglo;

    public MetodoBurbujaAvanzado(int[] arreglo){
        System.out.println("Se creó método burbuja avanzado");
        this.arreglo = arreglo;
    }

    public void sort(boolean asc){
        int tam = arreglo.length;
        int cantComparaciones = 0;
        int cantCambios = 0;
        boolean huboIntercambios;
        for (int i = 0; i < tam - 1; i++){
            huboIntercambios=false;
            for (int j = 0; j < tam - 1 - i; j++){
                cantComparaciones++; 

                if (asc){

                    // true ascendente
                    if (arreglo[j] > arreglo[j+1]){
                        huboIntercambios=true;
                        cantCambios++;
                        int aux = arreglo[j];
                        arreglo[j] = arreglo[j+1];
                        arreglo[j+1] = aux;
                    }
                } else {
                    // false descendente
                    if (arreglo[j] < arreglo[j+1]){
                        huboIntercambios=true;
                        cantCambios++;
                        int aux = arreglo[j];
                        arreglo[j] = arreglo[j+1];
                        arreglo[j+1] = aux;
                    }
                }

            }
            if(!huboIntercambios){
                    break;
            }
        }

        System.out.println("Comparaciones: " + cantComparaciones);
        System.out.println("Cambios: " + cantCambios);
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
}