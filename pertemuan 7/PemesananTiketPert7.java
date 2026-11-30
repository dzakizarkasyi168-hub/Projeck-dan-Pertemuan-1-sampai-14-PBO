
import java.util.Scanner;

// PERTEMUAN 3: CONTROL STATEMENT
// PERTEMUAN 4: FUNCTION AND PARAMETER
// PERTEMUAN 5: ENCAPSULATION
// PERTEMUAN 6: IMPLEMENTATION ENCAPSULATION
// PERTEMUAN 7: MEMORY MANAGEMENT

public class PemesananTiketPert7 {

    static Scanner input = new Scanner(System.in);

    // PERTEMUAN 7: STATIC VARIABLE
    static int jumlahPemesanan = 0;

    // PERTEMUAN 5: ENCAPSULATION
    private String nama;
    private String noIdentitas;
    private int pilih, jumlah, harga, total;
    private String wahana;

    // PERTEMUAN 6: CONSTRUCTOR
    public PemesananTiketPert7(String nama, String noIdentitas) {
        this.nama = nama;
        this.noIdentitas = noIdentitas;
    }

    // PERTEMUAN 5: SETTER METHOD
    public void setPilih(int pilih) {
        this.pilih = pilih;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setWahana(String wahana) {
        this.wahana = wahana;
    }

    // PERTEMUAN 5: GETTER METHOD
    public int getPilih() {
        return pilih;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getHarga() {
        return harga;
    }

    public String getWahana() {
        return wahana;
    }

    public String getNama() {
        return nama;
    }

    public String getNoIdentitas() {
        return noIdentitas;
    }

    // PERTEMUAN 4: FUNCTION VOID
    public void tampilkanMenu() {
        System.out.println("\n===== DAFTAR WAHANA =====");
        System.out.println("1. Komidi Putar - Rp25000");
        System.out.println("2. Bianglala - Rp40000");
        System.out.println("3. Roller Coaster - Rp50000");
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
            default:
                return "Tidak tersedia";
        }
    }

    // PERTEMUAN 4: FUNGSI REKURSIF
    // PERTEMUAN 7: LOCAL VARIABLE
    public int hitungTotal(int harga, int jumlah) {
        int totalSementara = 0;

        if (jumlah <= 0) {
            return totalSementara;
        } else {
            return harga + hitungTotal(harga, jumlah - 1);
        }
    }

    // PERTEMUAN 4: ARRAY SEBAGAI PARAMETER
    public void simpanJumlah(int[] data, int jumlah) {
        data[0] = jumlah;
    }

    // PERTEMUAN 4: FUNCTION VOID
    public void tampilkanRincian() {
        System.out.println("\n===== RINCIAN PEMESANAN =====");
        System.out.println("Nama Pengunjung : " + getNama());
        System.out.println("No Identitas    : " + getNoIdentitas());
        System.out.println("Wahana          : " + getWahana());
        System.out.println("Jumlah Tiket    : " + getJumlah());
        System.out.println("Harga Tiket     : Rp" + getHarga());
        System.out.println("Total Bayar     : Rp" + total);
    }

    // PERTEMUAN 6: PROSES PEMESANAN
    public void prosesPemesanan() {
        tampilkanMenu();

        System.out.print("Pilih wahana (1-3): ");
        setPilih(input.nextInt());

        if (getPilih() >= 1 && getPilih() <= 3) {
            setWahana(pilihWahana(getPilih()));
            setHarga(pilihHarga(getPilih()));

            System.out.print("Masukkan jumlah tiket: ");
            setJumlah(input.nextInt());

            if (getJumlah() > 0) {
                // PERTEMUAN 7: ARRAY SEBAGAI REFERENCE VARIABLE
                int[] dataTiket = new int[1];

                simpanJumlah(dataTiket, getJumlah());

                total = hitungTotal(getHarga(), dataTiket[0]);

                // PERTEMUAN 7: STATIC VARIABLE
                jumlahPemesanan++;

                tampilkanRincian();
            } else {
                System.out.println("Jumlah tiket tidak valid!");
            }
        } else {
            System.out.println("Pilihan wahana tidak tersedia!");
        }
    }

    // PERTEMUAN 7: STATIC METHOD
    public static void tampilkanStatistik() {
        System.out.println("\nJumlah Pemesanan Berhasil: " + jumlahPemesanan);
    }

    public static void main(String[] args) {

        // PERTEMUAN 6: OBJECT INSTANTIATION
        System.out.println("===== PEMESANAN TIKET WAHANA =====");

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nomor identitas: ");
        String noIdentitas = input.nextLine();

        // PERTEMUAN 7: REFERENCE VARIABLE
        PemesananTiketPert7 tiket = new PemesananTiketPert7(nama, noIdentitas);

        tiket.prosesPemesanan();

        tampilkanStatistik();
    }
}
