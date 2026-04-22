public class MetodoSeleccion {

    public MetodoSeleccion() {
        System.out.println("Se creó método selección");
    }

    // Orden ascendente
    public void sort(int[] arreglo) {
        int cantComparaciones = 0;
        int cantCambios = 0;

        for (int i = 0; i < arreglo.length - 1; i++) {
            int indiceDelMenor = i;

            for (int j = i + 1; j < arreglo.length; j++) {
                cantComparaciones++;
                if (arreglo[j] < arreglo[indiceDelMenor]) {
                    indiceDelMenor = j;
                }
            }

            if (indiceDelMenor != i) {
                cantCambios++;
                int aux = arreglo[i];
                arreglo[i] = arreglo[indiceDelMenor];
                arreglo[indiceDelMenor] = aux;
            }
        }

        System.out.println("Comparaciones: " + cantComparaciones);
        System.out.println("Cambios: " + cantCambios);
    }

    // Orden descendente
    public void sortDes(int[] arreglo) {
        int cantComparaciones = 0;
        int cantCambios = 0;

        for (int i = 0; i < arreglo.length - 1; i++) {
            int indiceDelMayor = i;

            for (int j = i + 1; j < arreglo.length; j++) {
                cantComparaciones++;
                if (arreglo[j] > arreglo[indiceDelMayor]) {
                    indiceDelMayor = j;
                }
            }

            if (indiceDelMayor != i) {
                cantCambios++;
                int aux = arreglo[i];
                arreglo[i] = arreglo[indiceDelMayor];
                arreglo[indiceDelMayor] = aux;
            }
        }

        System.out.println("Comparaciones: " + cantComparaciones);
        System.out.println("Cambios: " + cantCambios);
    }

    public void imprimirArreglo(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            if (i < arreglo.length - 1) {
                System.out.print(arreglo[i] + ", ");
            } else {
                System.out.println(arreglo[i]);
            }
        }
    }
}