
import java.util.Scanner;

// PERTEMUAN 6: IMPLEMENTATION ENCAPSULATION IN CASE STUDY
public class PemesananTiketPert6 {

    static Scanner input = new Scanner(System.in);

    // PERTEMUAN 5: ENCAPSULATION
    // PERTEMUAN 6: IMPLEMENTASI PRIVATE ATTRIBUTE
    private String nama;
    private String noIdentitas;
    private int pilih;
    private int jumlah;
    private int harga;
    private int total;
    private String wahana;

    // PERTEMUAN 6: CONSTRUCTOR
    // Constructor digunakan untuk memberikan nilai awal pada objek
    public PemesananTiketPert6(String nama, String noIdentitas) {
        this.nama = nama;
        this.noIdentitas = noIdentitas;
    }

    // PERTEMUAN 5: SETTER METHOD
    // PERTEMUAN 6: IMPLEMENTASI SETTER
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

    public void setTotal(int total) {
        this.total = total;
    }

    // PERTEMUAN 5: GETTER METHOD
    // PERTEMUAN 6: IMPLEMENTASI GETTER
    public String getNama() {
        return nama;
    }

    public String getNoIdentitas() {
        return noIdentitas;
    }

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

    public int getTotal() {
        return total;
    }

    // PERTEMUAN 4: FUNCTION AND PARAMETER
    // PERTEMUAN 3: CONTROL STATEMENT
    public void tampilkanMenu() {
        System.out.println("\n===== MENU TIKET WAHANA =====");
        System.out.println("1. Komidi Putar     - Rp25.000");
        System.out.println("2. Bianglala        - Rp40.000");
        System.out.println("3. Roller Coaster   - Rp50.000");
    }

    // PERTEMUAN 4: FUNCTION RETURNING VALUE
    // PERTEMUAN 3: SWITCH CASE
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

    // PERTEMUAN 4: FUNCTION RETURNING VALUE
    // PERTEMUAN 3: SWITCH CASE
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

    // PERTEMUAN 4: PARAMETER
    // PERTEMUAN 4: FUNGSI REKURSIF
    public int hitungTotal(int harga, int jumlah) {
        if (jumlah <= 0) {
            return 0;
        } else {
            return harga + hitungTotal(harga, jumlah - 1);
        }
    }

    // PERTEMUAN 4: ARRAY SEBAGAI PARAMETER
    public void simpanJumlah(int[] data, int jumlah) {
        data[0] = jumlah;
    }

    // PERTEMUAN 4: FUNCTION VOID
    // PERTEMUAN 5: GETTER METHOD
    // PERTEMUAN 6: PENERAPAN ENCAPSULATION
    public void tampilkanRincian() {
        System.out.println("\n===== RINCIAN PEMESANAN =====");
        System.out.println("Nama Pengunjung : " + getNama());
        System.out.println("No Identitas    : " + getNoIdentitas());
        System.out.println("Wahana          : " + getWahana());
        System.out.println("Harga Tiket     : Rp" + getHarga());
        System.out.println("Jumlah Tiket    : " + getJumlah());
        System.out.println("Total Bayar     : Rp" + getTotal());
    }

    // PERTEMUAN 3: CONTROL STATEMENT
    // PERTEMUAN 4: FUNCTION AND PARAMETER
    // PERTEMUAN 5: ENCAPSULATION
    // PERTEMUAN 6: IMPLEMENTATION ENCAPSULATION
    public void prosesPemesanan() {

        tampilkanMenu();

        // PERTEMUAN 3: INPUT DATA
        System.out.print("\nPilih wahana (1-3): ");
        setPilih(input.nextInt());

        // PERTEMUAN 3: SWITCH CASE
        setHarga(pilihHarga(getPilih()));
        setWahana(pilihWahana(getPilih()));

        // PERTEMUAN 3: IF ELSE
        if (getHarga() > 0) {

            System.out.print("Masukkan jumlah tiket: ");
            setJumlah(input.nextInt());

            // PERTEMUAN 3: IF ELSE
            if (getJumlah() > 0) {

                // PERTEMUAN 4: ARRAY
                int[] dataTiket = new int[1];
                simpanJumlah(dataTiket, getJumlah());

                // PERTEMUAN 4: FUNCTION DAN PARAMETER
                setTotal(hitungTotal(getHarga(), dataTiket[0]));

                tampilkanRincian();

            } else {
                System.out.println("Jumlah tiket tidak valid!");
            }

        } else {
            System.out.println("Pilihan wahana tidak tersedia!");
        }
    }

    // PERTEMUAN 3: MAIN METHOD
    // PERTEMUAN 6: PEMBUATAN OBJECT MENGGUNAKAN CONSTRUCTOR
    public static void main(String[] args) {

        System.out.println("===== PEMESANAN TIKET WAHANA =====");

        System.out.print("Masukkan nama pengunjung: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nomor identitas: ");
        String noIdentitas = input.nextLine();

        // PERTEMUAN 6: OBJECT INSTANTIATION
        // Membuat objek dengan memanggil constructor
        PemesananTiketPert6 tiket = new PemesananTiketPert6(nama, noIdentitas);

        // PERTEMUAN 4: METHOD CALLING
        tiket.prosesPemesanan();
    }
}
