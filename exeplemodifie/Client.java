package exeplemodifie;

public class Client {
    public static void main(String[] args) {
        Fenetre fenetre1 = new DecorateurAugmenterLuminosite(
                new DecorateurCurseurVertical(new FenetreSimple()));
        fenetre1.dessiner();
        fenetre1.decrire();

        System.out.println("---");

        Fenetre fenetre2 = new DecorateurDiminuerLuminosite(
                new DecorateurCurseurHorizontal(new FenetreSimple()));
        fenetre2.dessiner();
        fenetre2.decrire();
    }
}
