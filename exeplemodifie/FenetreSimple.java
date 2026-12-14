package exeplemodifie;

public class FenetreSimple implements Fenetre {
    @Override
    public void dessiner() {
        System.out.println("Dessiner une fenetre simple");
    }

    @Override
    public void decrire() {
        System.out.println("Fenetre simple");
    }
}
