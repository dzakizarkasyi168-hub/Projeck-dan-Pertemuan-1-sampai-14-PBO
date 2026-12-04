package pertemuan10;

public class Sapi extends Hewan {

    public Sapi(int u, String h, String k, String m) {
        super(u, h, k, m);
    }

    @Override
    public void suara() {
        System.out.println("Suara: Moo Moo!");
    }
}