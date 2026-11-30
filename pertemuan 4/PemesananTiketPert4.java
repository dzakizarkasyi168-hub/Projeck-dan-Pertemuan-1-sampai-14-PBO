
import java.util.Scanner;

public class PemesananTiketPert4 {

    static Scanner input = new Scanner(System.in);

    // ==========================================
    // PERTEMUAN 3
    // MATERI: CONTROL STATEMENT
    // ==========================================

    // PERTEMUAN 4
    // MATERI: FUNCTION AND PARAMETER

    // Materi: Function Void
    // Function untuk menampilkan menu wahana
    public static void tampilkanMenu() {
        System.out.println("================================");
        System.out.println("     PEMESANAN TIKET WAHANA");
        System.out.println("================================");
        System.out.println("1. Komidi Putar    - Rp25.000");
        System.out.println("2. Bianglala       - Rp40.000");
        System.out.println("3. Roller Coaster  - Rp50.000");
        System.out.println("================================");
    }

    // Materi: Function Returning Value
    // Materi: Parameter dan Argument
    // Function untuk menentukan harga wahana
    public static int pilihHarga(int pilih) {

        // Pertemuan 3: Switch Case
        switch (pilih) {
            case 1:
                return 25000;

            case 2:
                return 40000;

            case 3:
                return 50000;

            // Pertemuan 3: Default
            default:
                return 0;
        }
    }

    // Materi: Function Returning Value
    // Function untuk menentukan nama wahana
    public static String pilihWahana(int pilih) {

        // Pertemuan 3: Switch Case
        switch (pilih) {
            case 1:
                return "Komidi Putar";

            case 2:
                return "Bianglala";

            case 3:
                return "Roller Coaster";

            default:
                return "Tidak tersedia";
        }
    }

    // Materi: Value Parameter
    // Parameter primitif int menerima salinan nilai
    // Materi: Fungsi Rekursif
    // Function memanggil dirinya sendiri
    public static int hitungTotal(int harga, int jumlah) {

        if (jumlah <= 0) {
            return 0;
        }

        return harga + hitungTotal(harga, jumlah - 1);
    }

    // Materi: Reference Parameter
    // Menggunakan array sebagai parameter.
    // Java meneruskan salinan nilai referensi array.
    public static void simpanJumlah(int[] data, int jumlah) {
        data[0] = jumlah;
    }

    // Materi: Function Void
    // Materi: Parameter dan Argument
    // Function untuk menampilkan rincian pemesanan
    public static void tampilkanRincian(
            String wahana, int harga, int jumlah, int total) {

        System.out.println("\n================================");
        System.out.println("       RINCIAN PEMESANAN");
        System.out.println("================================");
        System.out.println("Wahana       : " + wahana);
        System.out.println("Harga Tiket  : Rp" + harga);
        System.out.println("Jumlah Tiket : " + jumlah);
        System.out.println("Total Harga  : Rp" + total);
        System.out.println("================================");
        System.out.println("Pemesanan berhasil!");
    }

    public static void main(String[] args) {

        int pilih, harga, jumlah, total;
        String wahana;

        // Materi: Deklarasi dan Pemanggilan Function
        tampilkanMenu();

        System.out.print("Pilih wahana (1-3): ");
        pilih = input.nextInt();

        // Materi: Pemanggilan Function dengan Argument
        harga = pilihHarga(pilih);
        wahana = pilihWahana(pilih);

        // Pertemuan 3: If Else
        if (harga > 0) {

            System.out.print("Masukkan jumlah tiket: ");
            jumlah = input.nextInt();

            // Pertemuan 3: If Else
            if (jumlah > 0) {

                // Materi: Reference Parameter
                int[] dataJumlah = new int[1];
                simpanJumlah(dataJumlah, jumlah);

                jumlah = dataJumlah[0];

                // Materi: Pemanggilan Function Rekursif
                total = hitungTotal(harga, jumlah);

                // Materi: Pemanggilan Function Void
                tampilkanRincian(
                    wahana, harga, jumlah, total
                );

            } else {
                System.out.println("Jumlah tiket tidak valid!");
            }

        } else {
            System.out.println("Pilihan wahana tidak tersedia!");
        }

        input.close();
    }
}
