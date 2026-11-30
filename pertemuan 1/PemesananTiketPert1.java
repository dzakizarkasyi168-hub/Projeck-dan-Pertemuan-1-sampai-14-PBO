
import java.util.Scanner;

public class PemesananTiketPert1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilih, jumlah, harga = 0;
        String wahana = "";

        System.out.println("================================");
        System.out.println("    PEMESANAN TIKET WAHANA");
        System.out.println("================================");
        System.out.println("1. Komidi Putar  - Rp25.000");
        System.out.println("2. Bianglala     - Rp40.000");
        System.out.println("3. Roller Coaster - Rp50.000");
        System.out.println("================================");

        System.out.print("Pilih wahana (1-3): ");
        pilih = input.nextInt();

        switch (pilih) {
            case 1:
                wahana = "Komidi Putar";
                harga = 25000;
                break;

            case 2:
                wahana = "Bianglala";
                harga = 40000;
                break;

            case 3:
                wahana = "Roller Coaster";
                harga = 50000;
                break;

            default:
                System.out.println("Pilihan wahana tidak tersedia!");
                break;
        }

        if (harga > 0) {
            System.out.print("Masukkan jumlah tiket: ");
            jumlah = input.nextInt();

            if (jumlah > 0) {
                int total = harga * jumlah;

                System.out.println("\n================================");
                System.out.println("       RINCIAN PEMESANAN");
                System.out.println("================================");
                System.out.println("Wahana       : " + wahana);
                System.out.println("Harga Tiket  : Rp" + harga);
                System.out.println("Jumlah Tiket : " + jumlah);
                System.out.println("Total Harga  : Rp" + total);
                System.out.println("================================");
                System.out.println("Pemesanan berhasil!");
            } else {
                System.out.println("Jumlah tiket tidak valid!");
            }
        }

        input.close();
    }
}
