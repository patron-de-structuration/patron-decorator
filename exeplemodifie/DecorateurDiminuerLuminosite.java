package exeplemodifie;

public class DecorateurDiminuerLuminosite extends DecorateurFenetre {

    public DecorateurDiminuerLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        diminuerLuminosite();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println(" + Diminution de la luminosite");
    }

    public void diminuerLuminosite() {
        System.out.println("Diminuer la luminosite de la fenetre");
    }
}
