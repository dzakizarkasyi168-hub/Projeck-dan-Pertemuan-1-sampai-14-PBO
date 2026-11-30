
import java.util.Scanner;

public class PemesananTiketPert2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama, wahana;
        int pilih, jumlah, harga, total, pembayaran, kembalian;

        System.out.println("================================");
        System.out.println("      PEMESANAN TIKET WAHANA");
        System.out.println("================================");

        System.out.print("Nama pengunjung: ");
        nama = input.nextLine();

        System.out.println("\nDaftar Wahana:");
        System.out.println("1. Komidi Putar - Rp25000");
        System.out.println("2. Bianglala    - Rp40000");
        System.out.println("3. Waterpark    - Rp60000");

        System.out.print("Pilih wahana: ");
        pilih = input.nextInt();

        System.out.print("Jumlah tiket: ");
        jumlah = input.nextInt();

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
                wahana = "Waterpark";
                harga = 60000;
                break;
            default:
                System.out.println("Pilihan wahana tidak tersedia!");
                input.close();
                return;
        }

        total = harga * jumlah;

        System.out.println("\nTotal pembayaran: Rp" + total);

        System.out.print("Uang pembayaran: Rp");
        pembayaran = input.nextInt();

        System.out.println("\n================================");
        System.out.println("       STRUK PEMESANAN TIKET");
        System.out.println("================================");
        System.out.println("Nama pengunjung : " + nama);
        System.out.println("Wahana          : " + wahana);
        System.out.println("Harga tiket     : Rp" + harga);
        System.out.println("Jumlah tiket    : " + jumlah);
        System.out.println("Total harga     : Rp" + total);

        if (pembayaran >= total) {
            kembalian = pembayaran - total;

            System.out.println("Uang pembayaran : Rp" + pembayaran);
            System.out.println("Kembalian       : Rp" + kembalian);
            System.out.println("Status          : Pembayaran berhasil!");
        } else {
            System.out.println("Uang pembayaran : Rp" + pembayaran);
            System.out.println("Status          : Uang Anda kurang!");
            System.out.println("Kekurangan      : Rp" + (total - pembayaran));
        }

        System.out.println("================================");

        input.close();
    }
}
