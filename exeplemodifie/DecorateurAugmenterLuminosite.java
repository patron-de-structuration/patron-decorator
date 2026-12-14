package exeplemodifie;

public class DecorateurAugmenterLuminosite extends DecorateurFenetre {

    public DecorateurAugmenterLuminosite(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        augmenterLuminosite();
    }

    @Override
    public void decrire() {
        super.decrire();
        System.out.println(" + Augmentation de la luminosite");
    }

    public void augmenterLuminosite() {
        System.out.println("Augmenter la luminosite de la fenetre");
    }
}