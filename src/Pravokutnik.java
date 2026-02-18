public class Pravokutnik extends GeometrijskiLik {

    private double a, b;

    public Pravokutnik(String imeLika, double a, double b) {
        super(imeLika);
        this.a = a;
        this.b = b;
    }

    @Override
    public double povrsina() {
        return a * b;
    }

    @Override
    public double opseg() {
        return 2 * (a + b);
    }

    public double getPovrsina() {
        return povrsina();
    }

    public double getOpseg() {
        return opseg();
    }
}
