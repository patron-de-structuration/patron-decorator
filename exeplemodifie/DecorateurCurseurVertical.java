package exeplemodifie;

public class DecorateurCurseurVertical extends DecorateurFenetre {

    public DecorateurCurseurVertical(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerCurseurVertical();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println(" + Curseur vertical");
    }

    public void dessinerCurseurVertical() {
        System.out.println("Dessiner le curseur vertical");
    }
}