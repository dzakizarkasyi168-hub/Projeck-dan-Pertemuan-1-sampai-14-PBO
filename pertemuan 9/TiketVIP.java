
public class TiketVIP extends PemesananTiket {

    // CONSTRUCTOR
    public TiketVIP(String nama, String noIdentitas) {
        super(nama, noIdentitas);
    }

    // PERTEMUAN 9: METHOD OVERRIDING
    @Override
    public int getBiayaTambahan() {
        return 25000;
    }

    @Override
    public String getJenisTiket() {
        return "VIP";
    }
}
