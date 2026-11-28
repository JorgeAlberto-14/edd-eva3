
package eva3_1_ordenaminetos;

/**
 *
 * @author TheGa
 */
public class EVA3_1_ordenaminetos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int[] original, selection,insertion, bubble;
        long ini, fin, tiempo;
        original = new int[10];
        
        //llenamos el arreglo
        llenar(original);
        System.out.println("+++++++++++++++++++ARREGLO ORIGINAL+++++++++++++++");
        imprimir(original);
        

        //SELECTION SORT
        System.out.println("+++++++++++++++++++SELECTION SORT+++++++++++++++");
        selection = copiar(original);
        ini = System.nanoTime();
        selectionSort(selection);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(selection);
        System.out.println("selection Sort = " + tiempo); 
        
        //insertion Sort
        System.out.println("+++++++++++++++++INSERTION SORT+++++++++++++++");
        insertion = copiar(original);
        ini = System.nanoTime();
        insertionSort(insertion);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(insertion);
        System.out.println("insertion Sort = " + tiempo);
        
        //bubble Sort
        System.out.println("+++++++++++++++++BUBBLE SORT+++++++++++++++");
        bubble = copiar(original);
        ini = System.nanoTime();
        bubbleSort(bubble);
        fin = System.nanoTime();
        tiempo = fin - ini;
        imprimir(bubble);
        System.out.println("bubble Sort = " + tiempo);
    }
    
    public static void llenar(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = (int) (Math.random() * 100);
        }
    }
    public static void imprimir(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("[" + arreglo[i] + "]");
        }
        System.out.println("");
    }
    public static int[] copiar(int[] arreglo){
        int resu[] = new int[arreglo.length];
        for (int i = 0; i < arreglo.length; i++) {
            resu[i] = arreglo[i];
        }
        return resu;
    }
    //METODOS DE ORDENAMIENTO
    public static void selectionSort(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {//controla las pasadas
            int min = i; //cuando empiezo, el mas pequeño es el primer elemento
            for (int j = i + 1; j < arreglo.length; j++) {//busca el valor mas pequeño
                if(arreglo[min] > arreglo[j]) //NUEVO MINIMO
                    min = j;
                    
            }
            //INTERCAMBIO O SWAP
            int temp = arreglo[min];
            arreglo[min] = arreglo[i];
            arreglo[i] = temp;
            
        }
    }
    public static void insertionSort(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = i; j > 0; j--) {
                if(arreglo[j] < arreglo [j-1]){
                    //intecambio o swap
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j-1];
                    arreglo[j-1] = temp;
                }
        }
    }
    
}
    public static void bubbleSort(int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length -1 ; j++) {
                if(arreglo[j] > arreglo[j + 1]){
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
            
        }
    }
    
    public static void quickSort(int[] arreglo){
        quickSortRec(arreglo, 0, arreglo.length - 1);
    }
    
    private static void quickSortRec(int[] arreglo, int ini, int fin){
        //CONDICION PARA EVITAR RECURSIVIDAD        
        //SELECCIONAR EPIVOTE --> CUALQUIERA, NOSOTROS EL 1ER ELEMENTO.
        //UN CICLO QUE SE REPITE MIENTRAS LOS INDICES NO SE CRUCEN
             //UN CICLO QUE BUSQUE LOS MAS GRANDES QUE EL PIVOTE
             //UN CICLO QUE BUSQUE LOS MAS PEQUEÑOS
             //SI NO SE HAN CRUZADO, PERO SE DETUVIERON
                  //INTERCAMBIAR
             //SI SE CRUZAN:
                //INTERCAMBIAR SMALL CON PIVOTE --> SMALL ES NUEVO PIVOTE
                //TERMINAR CICLO PRINCIPAL
        //LLAMADAS (2 IZQ Y DER DE PIVOTE) RECURSIVAS
        
    }

}
