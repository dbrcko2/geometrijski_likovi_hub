public class GeometrijskiLikDriver {
    public static void main(String[] args) {

        Ucilica ucilica = new Ucilica();

        GeometrijskiLik k1 = new Krug("Krug1", 3);
        GeometrijskiLik p1 = new Pravokutnik("Pravokutnik1", 4, 5);
        GeometrijskiLik t1 = new Trokut("Trokut1", 3, 4, 5);

        ucilica.dodaj(k1);
        ucilica.dodaj(p1);
        ucilica.dodaj(t1);

        ucilica.dodaj();

        System.out.println("=== Prije sortiranja ===");
        ucilica.ispisiSve();

        ucilica.sortirajPoPovrsini();

        System.out.println("\n=== Nakon sortiranja po površini ===");
        ucilica.ispisiSve();
    }
}
