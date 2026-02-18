import java.util.*;

public class Ucilica {

    private List<GeometrijskiLik> listaLikova = new ArrayList<>();

    public void dodaj(GeometrijskiLik lik) {
        listaLikova.add(lik);
    }

    // Dodavanje lika putem Scannera i menija
    public void dodaj() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Odaberi lik:");
        System.out.println("1 - Trokut");
        System.out.println("2 - Krug");
        System.out.println("3 - Pravokutnik");

        int izbor = sc.nextInt();

        switch (izbor) {
            case 1 -> {
                System.out.print("Unesi ime lika: ");
                String ime = sc.next();
                System.out.print("Unesi stranice a, b, c: ");
                double a = sc.nextDouble();
                double b = sc.nextDouble();
                double c = sc.nextDouble();
                listaLikova.add(new Trokut(ime, a, b, c));
            }
            case 2 -> {
                System.out.print("Unesi ime lika: ");
                String ime = sc.next();
                System.out.print("Unesi radijus: ");
                double r = sc.nextDouble();
                listaLikova.add(new Krug(ime, r));
            }
            case 3 -> {
                System.out.print("Unesi ime lika: ");
                String ime = sc.next();
                System.out.print("Unesi stranice a i b: ");
                double a = sc.nextDouble();
                double b = sc.nextDouble();
                listaLikova.add(new Pravokutnik(ime, a, b));
            }
            default -> System.out.println("Neispravan izbor!");
        }
    }

    public void ispisiSve() {
        for (GeometrijskiLik lik : listaLikova) {
            System.out.printf(
                    "%s | Površina: %.2f | Opseg: %.2f%n",
                    lik,
                    lik.povrsina(),
                    lik.opseg()
            );
        }
    }

    public void sortirajPoPovrsini() {
        Collections.sort(listaLikova);
    }
}
