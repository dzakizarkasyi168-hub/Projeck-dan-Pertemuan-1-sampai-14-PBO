package pertemuan10;

public class Hewan {
    protected int umur;
    protected String habitat;
    protected String keunikan;
    protected String makanan;

    public Hewan(int umur, String habitat, String keunikan, String makanan) {
        this.umur = umur;
        this.habitat = habitat;
        this.keunikan = keunikan;
        this.makanan = makanan;
    }

    public void suara() {
        System.out.println("Suara hewan");
    }

    public void info() {
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Habitat: " + habitat);
        System.out.println("Keunikan: " + keunikan);
        System.out.println("Makanan: " + makanan);
    }
}