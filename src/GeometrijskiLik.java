public abstract class GeometrijskiLik implements Comparable<GeometrijskiLik> {

    protected String imeLika;

    public GeometrijskiLik(String imeLika) {
        this.imeLika = imeLika;
    }

    public abstract double povrsina();
    public abstract double opseg();

    @Override
    public int compareTo(GeometrijskiLik other) {
        return Double.compare(this.povrsina(), other.povrsina());
    }

    @Override
    public String toString() {
        return imeLika;
    }
}
