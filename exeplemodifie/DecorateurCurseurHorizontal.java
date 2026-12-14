package exeplemodifie;

public class DecorateurCurseurHorizontal extends DecorateurFenetre {

    public DecorateurCurseurHorizontal(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        dessinerCurseurHorizontal();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println(" + Curseur horizontal");
    }

    public void dessinerCurseurHorizontal() {
        System.out.println("Dessiner le curseur horizontal");
    }
}

