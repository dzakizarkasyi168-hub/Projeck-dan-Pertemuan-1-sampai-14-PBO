package pertemuan10;

public class Bebek extends Hewan {

    public Bebek(int u, String h, String k, String m) {
        super(u, h, k, m);
    }

    @Override
    public void suara() {
        System.out.println("Suara: Kwek Kwek!");
    }
}