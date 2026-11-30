
public class DataPengunjung {

    // PERTEMUAN 9: SUPERCLASS
    private String nama;
    private String noIdentitas;

    // CONSTRUCTOR
    public DataPengunjung(String nama, String noIdentitas) {
        this.nama = nama;
        this.noIdentitas = noIdentitas;
    }

    // ENCAPSULATION: SETTER DAN GETTER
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
