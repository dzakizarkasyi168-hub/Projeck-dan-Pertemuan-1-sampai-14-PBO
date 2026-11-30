
import java.util.Scanner;

public class PemesananTiketPert3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilih, jumlah, harga = 0;
        String wahana = "";

        // PERTEMUAN 3
        // Materi: Control Statement

        // Menampilkan daftar wahana
        System.out.println("================================");
        System.out.println("     PEMESANAN TIKET WAHANA");
        System.out.println("================================");
        System.out.println("1. Komidi Putar - Rp25.000");
        System.out.println("2. Bianglala - Rp40.000");
        System.out.println("3. Roller Coaster - Rp50.000");
        System.out.println("================================");

        System.out.print("Pilih wahana (1-3): ");
        pilih = input.nextInt();

        // Materi: Switch Case
        switch (pilih) {

            case 1:
                wahana = "Komidi Putar";
                harga = 25000;

                // Materi: Break
                break;

            case 2:
                wahana = "Bianglala";
                harga = 40000;

                // Materi: Break
                break;

            case 3:
                wahana = "Roller Coaster";
                harga = 50000;

                // Materi: Break
                break;

            // Materi: Default
            default:
                System.out.println("Pilihan tidak tersedia!");
                break;
        }

        // Materi: If Else
        if (harga > 0) {

            System.out.print("Masukkan jumlah tiket: ");
            jumlah = input.nextInt();

            if (jumlah > 0) {

                int total = harga * jumlah;

                System.out.println("\nRINCIAN PEMESANAN");
                System.out.println("Wahana: " + wahana);
                System.out.println("Harga: Rp" + harga);
                System.out.println("Jumlah: " + jumlah);
                System.out.println("Total: Rp" + total);

            } else {
                System.out.println("Jumlah tiket tidak valid!");
            }

        } else {
            System.out.println("Pemesanan gagal!");
        }

        input.close();
    }
}
