import java.util.Arrays;

public class SimpleQuickSort {

    static int jumlahPerbandingan = 0;
    static int jumlahPertukaran = 0;

    public static void quickSort(int[] arr, int bawah, int atas) {
        if (bawah < atas) {
            int indeksPartisi = partisi(arr, bawah, atas);
            quickSort(arr, bawah, indeksPartisi - 1);
            quickSort(arr, indeksPartisi + 1, atas);
        }
    }

    private static int partisi(int[] arr, int bawah, int atas) {
        int poros = arr[atas];       
        int i = bawah - 1;

        for (int j = bawah; j < atas; j++) {
            jumlahPerbandingan++;
            if (arr[j] <= poros) {
                i++;
                int sementara = arr[i];
                arr[i] = arr[j];
                arr[j] = sementara;
                jumlahPertukaran++;
            }
        }

        int sementara = arr[i + 1];
        arr[i + 1] = arr[atas];
        arr[atas] = sementara;
        jumlahPertukaran++;
        return i + 1;
    }

    public static void main(String[] args) {
        int[] data = {45, 12, 78, 33, 9, 56, 21};

        System.out.println("Data Awal : " + Arrays.toString(data));

        quickSort(data, 0, data.length - 1);

        System.out.println("Hasil     : " + Arrays.toString(data));
        System.out.println("Jumlah Perbandingan : " + jumlahPerbandingan);
        System.out.println("Jumlah Pertukaran   : " + jumlahPertukaran);
    }
}
