import java.util.Arrays;

public class SimpleBubbleSort {

    static int jumlahPerbandingan = 0;
    static int jumlahPertukaran = 0;

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean adaPertukaran = false;
            for (int j = 0; j < n - 1 - i; j++) {
                jumlahPerbandingan++;
                if (arr[j] > arr[j + 1]) {
                    int sementara = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = sementara;
                    jumlahPertukaran++;
                    adaPertukaran = true;
                }
            }
            if (!adaPertukaran) break;  
        }
    }

    public static void main(String[] args) {
        int[] data = {45, 12, 78, 33, 9, 56, 21};

        System.out.println("Data Awal : " + Arrays.toString(data));

        bubbleSort(data);

        System.out.println("Hasil     : " + Arrays.toString(data));
        System.out.println("Jumlah Perbandingan : " + jumlahPerbandingan);
        System.out.println("Jumlah Pertukaran   : " + jumlahPertukaran);
    }
}