package codejava;

public class Client {
    public static void main(String[] args) {
        Fenetre fenetre = new DecorateurCurseurHorizontal(
                new DecorateurCurseurVertical(new FenetreSimple()));
        fenetre.dessiner();
        fenetre.decrire();
    }
}
