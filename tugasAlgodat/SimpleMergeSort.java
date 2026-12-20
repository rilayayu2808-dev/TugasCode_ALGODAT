import java.util.Arrays;

public class SimpleMergeSort {

    static int jumlahPerbandingan = 0;
    static int jumlahPertukaran = 0;

    public static void mergeSort(int[] arr, int kiri, int kanan) {
        if (kiri < kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            mergeSort(arr, kiri, tengah);
            mergeSort(arr, tengah + 1, kanan);
            gabungkan(arr, kiri, tengah, kanan);
        }
    }

    private static void gabungkan(int[] arr, int kiri, int tengah, int kanan) {
        int ukuranKiri = tengah - kiri + 1;
        int ukuranKanan = kanan - tengah;

        int[] bagKiri = new int[ukuranKiri];
        int[] bagKanan = new int[ukuranKanan];

        for (int i = 0; i < ukuranKiri; i++)
            bagKiri[i] = arr[kiri + i];
        for (int j = 0; j < ukuranKanan; j++)
            bagKanan[j] = arr[tengah + 1 + j];

        int i = 0, j = 0;
        int k = kiri;
        while (i < ukuranKiri && j < ukuranKanan) {
            jumlahPerbandingan++;
            if (bagKiri[i] <= bagKanan[j]) {
                arr[k] = bagKiri[i];
                i++;
            } else {
                arr[k] = bagKanan[j];
                j++;
            }
            jumlahPertukaran++;
            k++;
        }

        while (i < ukuranKiri) {
            arr[k] = bagKiri[i];
            jumlahPertukaran++;
            i++;
            k++;
        }

        while (j < ukuranKanan) {
            arr[k] = bagKanan[j];
            jumlahPertukaran++;
            j++;
            k++;
        }
    }

    public static void main(String[] args) {
        int[] data = {45, 12, 78, 33, 9, 56, 21};

        System.out.println("Data Awal : " + Arrays.toString(data));

        mergeSort(data, 0, data.length - 1);

        System.out.println("Hasil     : " + Arrays.toString(data));
        System.out.println("Jumlah Perbandingan : " + jumlahPerbandingan);
        System.out.println("Jumlah Pertukaran   : " + jumlahPertukaran);
    }
}
