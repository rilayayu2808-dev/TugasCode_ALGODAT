import java.util.Arrays;

public class SimpleShellSort {

    static int jumlahPerbandingan = 0;
    static int jumlahPertukaran = 0;

    public static void shellSort(int[] arr) {
        int n = arr.length;
        for (int jarak = n / 2; jarak > 0; jarak /= 2) {
            for (int i = jarak; i < n; i++) {
                int sementara = arr[i];
                int j = i;
                while (j >= jarak) {
                    jumlahPerbandingan++;
                    if (arr[j - jarak] > sementara) {
                        arr[j] = arr[j - jarak];   
                        jumlahPertukaran++;
                        j -= jarak;
                    } else {
                        break;
                    }
                }
                arr[j] = sementara;
            }
        }
    }

    public static void main(String[] args) {
        int[] data = {45, 12, 78, 33, 9, 56, 21};

        System.out.println("Data Awal : " + Arrays.toString(data));

        shellSort(data);

        System.out.println("Hasil     : " + Arrays.toString(data));
        System.out.println("Jumlah Perbandingan : " + jumlahPerbandingan);
        System.out.println("Jumlah Pertukaran   : " + jumlahPertukaran);
    }
}