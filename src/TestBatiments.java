public class TestBatiments {
    public static void main(String[] args) {
        Batiment b = new Batiment("12 Rue de Paris", 150);
        Maison m = new Maison("5 Avenue des Fleurs", 120, 4, 50);
        Immeuble i = new Immeuble("20 Boulevard Central", 500, 10);
        System.out.println(b.toString());
        System.out.println(m.toString());
        System.out.println(i.toString());
    }
}

