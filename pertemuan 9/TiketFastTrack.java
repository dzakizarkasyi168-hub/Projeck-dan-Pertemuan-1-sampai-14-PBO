
public class TiketFastTrack extends PemesananTiket {

    // CONSTRUCTOR
    public TiketFastTrack(String nama, String noIdentitas) {
        super(nama, noIdentitas);
    }

    // PERTEMUAN 9: METHOD OVERRIDING
    @Override
    public int getBiayaTambahan() {
        return 15000;
    }

    @Override
    public String getJenisTiket() {
        return "Fast Track";
    }
}
