import java.util.Arrays;

public class SimpleSelectionSort {

    static int jumlahPerbandingan = 0;
    static int jumlahPertukaran = 0;

    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int indeksMin = i;
            for (int j = i + 1; j < n; j++) {
                jumlahPerbandingan++;
                if (arr[j] < arr[indeksMin]) {
                    indeksMin = j;
                }
            }
            if (indeksMin != i) {
                int sementara = arr[indeksMin];
                arr[indeksMin] = arr[i];
                arr[i] = sementara;
                jumlahPertukaran++;
            }
        }
    }

    public static void main(String[] args) {
        int[] data = {45, 12, 78, 33, 9, 56, 21};

        System.out.println("Data Awal : " + Arrays.toString(data));

        selectionSort(data);

        System.out.println("Hasil     : " + Arrays.toString(data));
        System.out.println("Jumlah Perbandingan : " + jumlahPerbandingan);
        System.out.println("Jumlah Pertukaran   : " + jumlahPertukaran);
    }
}