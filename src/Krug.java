public class Krug extends GeometrijskiLik {

    private double r;

    public Krug(String imeLika, double r) {
        super(imeLika);
        this.r = r;
    }

    @Override
    public double povrsina() {
        return Math.PI * r * r;
    }

    @Override
    public double opseg() {
        return 2 * Math.PI * r;
    }

    public double getPovrsina() {
        return povrsina();
    }

    public double getOpseg() {
        return opseg();
    }
}
