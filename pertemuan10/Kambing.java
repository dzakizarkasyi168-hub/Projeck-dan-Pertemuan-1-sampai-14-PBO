package pertemuan10;

public class Kambing extends Hewan {

    public Kambing(int u, String h, String k, String m) {
        super(u, h, k, m);
    }

    @Override
    public void suara() {
        System.out.println("Suara: Mbee Mbee!");
    }
}