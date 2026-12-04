// dato un array di numeri casuali da 1 a 100 creare un secondo array con i multipli dati da un numero in input
import java.util.*;
public class Multipli {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("insersci dimensione array");
        int dim = scanner.nextInt();
        int[] array = new int[dim], arr2=new int[dim];
        caricaArray(array);
        stampaArray(array);
        System.out.print("inserisci un numero k");
        int k = scanner.nextInt();
        arr2 =multipli (k,array);
        stampaArray(arr2);


    }

    static void caricaArray(int[] arr) {
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100) + 1;

        }
    }

    static void stampaArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=0)  System.out.print(arr[i] + " ");


        }
    }

    static int[]  multipli( int num, int[] arr) {
        int[] arr1=new int[arr.length];
        int cont = 0;
        for (int i = 0;i<arr.length; i++) {
            if (arr[i] % num == 0){
                arr1[cont] = arr[i];
                cont++;
            }
        }
        return arr1;
    }

    static void stampa2(int[] arr2) {
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i] + " ");
        }

    }
}


