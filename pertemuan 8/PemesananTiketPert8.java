
import java.util.Scanner;

// PERTEMUAN 3: CONTROL STATEMENT
// PERTEMUAN 4: FUNCTION AND PARAMETER
// PERTEMUAN 5: ENCAPSULATION
// PERTEMUAN 6: IMPLEMENTATION ENCAPSULATION
// PERTEMUAN 7: MEMORY MANAGEMENT
// PERTEMUAN 8: INHERITANCE BASIC

// PERTEMUAN 8: SUPERCLASS
class DataPengunjungPert8 {

    // PERTEMUAN 5: ENCAPSULATION
    private String nama;
    private String noIdentitas;

    // PERTEMUAN 6: CONSTRUCTOR
    public DataPengunjungPert8(String nama, String noIdentitas) {
        this.nama = nama;
        this.noIdentitas = noIdentitas;
    }

    // PERTEMUAN 5: SETTER DAN GETTER
    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setNoIdentitas(String noIdentitas) {
        this.noIdentitas = noIdentitas;
    }

    public String getNoIdentitas() {
        return noIdentitas;
    }
}

// PERTEMUAN 8: SUBCLASS MENGGUNAKAN INHERITANCE
public class PemesananTiketPert8 extends DataPengunjungPert8 {

    static Scanner input = new Scanner(System.in);

    // PERTEMUAN 7: STATIC VARIABLE
    static int jumlahPemesanan = 0;

    // PERTEMUAN 5: ENCAPSULATION
    private int jumlahPengunjung;
    private int totalPembayaran;

    private String[] daftarWahana;
    private int[] daftarHarga;

    // PERTEMUAN 6 DAN 8: CONSTRUCTOR DAN SUPER
    public PemesananTiketPert8(String nama, String noIdentitas) {
        super(nama, noIdentitas);
    }

    public void setJumlahPengunjung(int jumlahPengunjung) {
        this.jumlahPengunjung = jumlahPengunjung;
    }

    public int getJumlahPengunjung() {
        return jumlahPengunjung;
    }

    public int getTotalPembayaran() {
        return totalPembayaran;
    }

    // PERTEMUAN 4: FUNCTION VOID
    public void tampilkanMenu() {
        System.out.println("\n===== DAFTAR WAHANA =====");
        System.out.println("1. Komidi Putar    - Rp25000");
        System.out.println("2. Bianglala       - Rp40000");
        System.out.println("3. Roller Coaster  - Rp50000");
        System.out.println("4. Rumah Hantu     - Rp30000");
        System.out.println("5. Kora-Kora       - Rp45000");
        System.out.println("6. Rumah Kaca      - Rp20000");
    }

    // PERTEMUAN 4: FUNCTION RETURNING VALUE
    public int pilihHarga(int pilih) {
        switch (pilih) {
            case 1:
                return 25000;
            case 2:
                return 40000;
            case 3:
                return 50000;
            case 4:
                return 30000;
            case 5:
                return 45000;
            case 6:
                return 20000;
            default:
                return 0;
        }
    }

    public String pilihWahana(int pilih) {
        switch (pilih) {
            case 1:
                return "Komidi Putar";
            case 2:
                return "Bianglala";
            case 3:
                return "Roller Coaster";
            case 4:
                return "Rumah Hantu";
            case 5:
                return "Kora-Kora";
            case 6:
                return "Rumah Kaca";
            default:
                return "Tidak tersedia";
        }
    }

    // PERTEMUAN 4: FUNGSI REKURSIF
    public int hitungTotal(int harga, int jumlah) {
        if (jumlah <= 0) {
            return 0;
        } else {
            return harga + hitungTotal(harga, jumlah - 1);
        }
    }

    // PERTEMUAN 8: PROSES PEMESANAN BANYAK PENGUNJUNG
    public void prosesPemesanan() {

        System.out.print("\nMasukkan jumlah pengunjung: ");
        setJumlahPengunjung(input.nextInt());

        if (getJumlahPengunjung() <= 0) {
            System.out.println("Jumlah pengunjung tidak valid!");
            return;
        }

        // PERTEMUAN 7: ARRAY SEBAGAI REFERENCE VARIABLE
        daftarWahana = new String[getJumlahPengunjung()];
        daftarHarga = new int[getJumlahPengunjung()];

        totalPembayaran = 0;

        // PERTEMUAN 3: PERULANGAN FOR
        for (int i = 0; i < getJumlahPengunjung(); i++) {

            System.out.println("\n===== PENGUNJUNG KE-" + (i + 1) + " =====");

            tampilkanMenu();

            int pilih;

            do {
                System.out.print("Pilih wahana (1-6): ");
                pilih = input.nextInt();

                if (pilih < 1 || pilih > 6) {
                    System.out.println("Pilihan tidak tersedia! Silakan pilih kembali.");
                }

            } while (pilih < 1 || pilih > 6);

            daftarWahana[i] = pilihWahana(pilih);
            daftarHarga[i] = pilihHarga(pilih);

            totalPembayaran += hitungTotal(daftarHarga[i], 1);
        }

        // PERTEMUAN 7: STATIC VARIABLE
        jumlahPemesanan++;

        tampilkanRincian();
    }

    // PERTEMUAN 4: FUNCTION VOID
    // PERTEMUAN 8: MENGGUNAKAN DATA DARI SUPERCLASS
    public void tampilkanRincian() {

        System.out.println("\n===== RINCIAN PEMESANAN =====");
        System.out.println("Nama Pemesan     : " + getNama());
        System.out.println("No Identitas     : " + getNoIdentitas());
        System.out.println("Total Pengunjung : " + getJumlahPengunjung() + " orang");

        for (int i = 0; i < getJumlahPengunjung(); i++) {
            System.out.println((i + 1) + ". " + daftarWahana[i]
                    + " : Rp" + daftarHarga[i]);
        }

        System.out.println("--------------------------------");
        System.out.println("Total Pembayaran : Rp" + totalPembayaran);
    }

    // PERTEMUAN 7: STATIC METHOD
    public static void tampilkanStatistik() {
        System.out.println("\nJumlah Pemesanan Berhasil: " + jumlahPemesanan);
    }

    public static void main(String[] args) {

        System.out.println("===== PEMESANAN TIKET WAHANA =====");

        System.out.print("Masukkan nama pemesan: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nomor identitas: ");
        String noIdentitas = input.nextLine();

        // PERTEMUAN 7: OBJECT INSTANTIATION
        PemesananTiketPert8 tiket =
                new PemesananTiketPert8(nama, noIdentitas);

        tiket.prosesPemesanan();

        tampilkanStatistik();
    }
}
