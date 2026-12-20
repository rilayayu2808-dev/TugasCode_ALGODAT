import java.util.Arrays;

public class SimpleInsertionSort {

    static int jumlahPerbandingan = 0;
    static int jumlahPertukaran = 0;

    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int kunci = arr[i];
            int j = i - 1;

            while (j >= 0) {
                jumlahPerbandingan++;
                if (arr[j] > kunci) {
                    arr[j + 1] = arr[j];   
                    jumlahPertukaran++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = kunci;
        }
    }

    public static void main(String[] args) {
        int[] data = {45, 12, 78, 33, 9, 56, 21};

        System.out.println("Data Awal : " + Arrays.toString(data));

        insertionSort(data);

        System.out.println("Hasil     : " + Arrays.toString(data));
        System.out.println("Jumlah Perbandingan : " + jumlahPerbandingan);
        System.out.println("Jumlah Pertukaran   : " + jumlahPertukaran);
    }
}