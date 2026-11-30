
import java.util.Scanner;

// PERTEMUAN 3: CONTROL STATEMENT
// PERTEMUAN 4: FUNCTION AND PARAMETER
// PERTEMUAN 5: ENCAPSULATION
// PERTEMUAN 6: IMPLEMENTATION ENCAPSULATION
// PERTEMUAN 7: MEMORY MANAGEMENT
// PERTEMUAN 8: INHERITANCE BASIC
// PERTEMUAN 9: INHERITANCE DETAILS

public class PemesananTiket extends DataPengunjung {

    static Scanner input = new Scanner(System.in);
    static int jumlahPemesanan = 0;

    // ENCAPSULATION
    private int jumlahPengunjung;
    private int totalPembayaran;
    private int pembayaran;
    private int kembalian;

    private String[] daftarWahana;
    private int[] daftarHarga;

    // CONSTRUCTOR DAN SUPER
    public PemesananTiket(String nama, String noIdentitas) {
        super(nama, noIdentitas);
    }

    // SETTER DAN GETTER
    public void setJumlahPengunjung(int jumlah) {
        this.jumlahPengunjung = jumlah;
    }

    public int getJumlahPengunjung() {
        return jumlahPengunjung;
    }

    // PERTEMUAN 9: METHOD OVERRIDING
    public int getBiayaTambahan() {
        return 0;
    }

    public String getJenisTiket() {
        return "Reguler";
    }

    // MENAMPILKAN MENU WAHANA
    public void tampilkanMenu() {
        System.out.println("\n===== DAFTAR WAHANA =====");
        System.out.println("1. Komidi Putar    - Rp25000");
        System.out.println("2. Bianglala       - Rp40000");
        System.out.println("3. Roller Coaster  - Rp50000");
        System.out.println("4. Rumah Hantu     - Rp30000");
        System.out.println("5. Kora-Kora       - Rp45000");
        System.out.println("6. Rumah Kaca      - Rp20000");
    }

    // FUNCTION RETURNING VALUE
    public int pilihHarga(int pilih) {
        switch (pilih) {
            case 1: return 25000;
            case 2: return 40000;
            case 3: return 50000;
            case 4: return 30000;
            case 5: return 45000;
            case 6: return 20000;
            default: return 0;
        }
    }

    public String pilihWahana(int pilih) {
        switch (pilih) {
            case 1: return "Komidi Putar";
            case 2: return "Bianglala";
            case 3: return "Roller Coaster";
            case 4: return "Rumah Hantu";
            case 5: return "Kora-Kora";
            case 6: return "Rumah Kaca";
            default: return "Tidak tersedia";
        }
    }

    // FUNCTION REKURSIF
    public int hitungTotal(int harga, int jumlah) {
        if (jumlah <= 0) {
            return 0;
        } else {
            return harga + hitungTotal(harga, jumlah - 1);
        }
    }

    // PROSES PEMESANAN
    public void prosesPemesanan() {

        if (jumlahPengunjung <= 0) {
            System.out.println("Jumlah pengunjung tidak valid!");
            return;
        }

        daftarWahana = new String[jumlahPengunjung];
        daftarHarga = new int[jumlahPengunjung];

        totalPembayaran = 0;

        // SETIAP PENGUNJUNG MEMILIH WAHANA
        for (int i = 0; i < jumlahPengunjung; i++) {

            System.out.println("\n===== PENGUNJUNG KE-" + (i + 1) + " =====");

            tampilkanMenu();

            int pilih;

            do {
                System.out.print("Pilih wahana (1-6): ");
                pilih = input.nextInt();

                if (pilih < 1 || pilih > 6) {
                    System.out.println("Pilihan tidak tersedia!");
                }

            } while (pilih < 1 || pilih > 6);

            daftarWahana[i] = pilihWahana(pilih);

            // HARGA WAHANA DITAMBAH BIAYA JALUR TIKET
            daftarHarga[i] = pilihHarga(pilih)
                    + getBiayaTambahan();

            totalPembayaran += hitungTotal(daftarHarga[i], 1);
        }

        tampilkanRincian();

        // PROSES PEMBAYARAN
        System.out.println("\n===== PEMBAYARAN =====");
        System.out.println("Total Pembayaran : Rp" + totalPembayaran);

        do {
            System.out.print("Masukkan uang pembayaran: Rp");
            pembayaran = input.nextInt();

            if (pembayaran < totalPembayaran) {
                System.out.println("Uang pembayaran kurang!");
                System.out.println("Kekurangan uang: Rp"
                        + (totalPembayaran - pembayaran));
                System.out.println("Silakan masukkan pembayaran kembali.\n");
            }

        } while (pembayaran < totalPembayaran);

        // MENGHITUNG KEMBALIAN
        kembalian = pembayaran - totalPembayaran;

        System.out.println("\n===== PEMBAYARAN BERHASIL =====");
        System.out.println("Total Pembayaran : Rp" + totalPembayaran);
        System.out.println("Uang Diterima    : Rp" + pembayaran);
        System.out.println("Kembalian        : Rp" + kembalian);

        jumlahPemesanan++;

        System.out.println("\nTerima kasih telah memesan tiket!");
    }

    // MENAMPILKAN RINCIAN PEMESANAN
    public void tampilkanRincian() {

        System.out.println("\n===== RINCIAN PEMESANAN =====");
        System.out.println("Nama Pemesan     : " + getNama());
        System.out.println("No Identitas     : " + getNoIdentitas());
        System.out.println("Jenis Tiket      : " + getJenisTiket());
        System.out.println("Total Pengunjung : " + jumlahPengunjung + " orang");

        for (int i = 0; i < jumlahPengunjung; i++) {
            System.out.println("\nPengunjung ke-" + (i + 1));
            System.out.println("Wahana      : " + daftarWahana[i]);
            System.out.println("Jenis Tiket : " + getJenisTiket());
            System.out.println("Total Harga : Rp" + daftarHarga[i]);
        }

        System.out.println("\n--------------------------------");
        System.out.println("Total Pembayaran : Rp" + totalPembayaran);
    }

    // STATIC METHOD
    public static void tampilkanStatistik() {
        System.out.println("\nJumlah Pemesanan Berhasil: " + jumlahPemesanan);
    }

    // PERTEMUAN 9: PERULANGAN PEMESANAN ULANG
    public static void main(String[] args) {

        String ulang;

        do {

            System.out.println("\n===== PEMESANAN TIKET WAHANA =====");

            System.out.print("Masukkan nama pemesan: ");
            String nama = input.nextLine();

            System.out.print("Masukkan nomor identitas: ");
            String noIdentitas = input.nextLine();

            System.out.print("Masukkan jumlah pengunjung: ");
            int jumlah = input.nextInt();

            if (jumlah <= 0) {
                System.out.println("Jumlah pengunjung tidak valid!");
                input.nextLine();
                ulang = "Y";
                continue;
            }

            // PILIH JALUR TIKET DI AWAL
            System.out.println("\n===== PILIH JALUR TIKET =====");
            System.out.println("1. Reguler");
            System.out.println("2. Fast Track (+Rp15000/orang)");
            System.out.println("3. VIP (+Rp25000/orang)");

            int pilihan;

            do {
                System.out.print("Pilih jalur tiket (1-3): ");
                pilihan = input.nextInt();

                if (pilihan < 1 || pilihan > 3) {
                    System.out.println("Pilihan jalur tidak tersedia!");
                }

            } while (pilihan < 1 || pilihan > 3);

            // PERTEMUAN 9: POLYMORPHISM
            PemesananTiket tiket;

            if (pilihan == 2) {
                tiket = new TiketFastTrack(nama, noIdentitas);
            } else if (pilihan == 3) {
                tiket = new TiketVIP(nama, noIdentitas);
            } else {
                tiket = new PemesananTiket(nama, noIdentitas);
            }

            tiket.setJumlahPengunjung(jumlah);

            tiket.prosesPemesanan();

            // MENAWARKAN PEMESANAN LAGI
            System.out.println("\n===== PEMESANAN SELESAI =====");
            System.out.print("Ingin memesan tiket lagi? (Y/N): ");
            ulang = input.next();

            while (!ulang.equalsIgnoreCase("Y")
                    && !ulang.equalsIgnoreCase("N")) {

                System.out.println("Pilihan tidak valid!");
                System.out.print("Masukkan Y atau N: ");
                ulang = input.next();
            }

            // MEMBERSIHKAN INPUT SEBELUM PEMESANAN BERIKUTNYA
            input.nextLine();

        } while (ulang.equalsIgnoreCase("Y"));

        tampilkanStatistik();

        System.out.println("\nTerima kasih telah menggunakan layanan kami!");
    }
}
