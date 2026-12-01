package village.lycanthropes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import village.model.CategorieAge;
import village.model.TypeHurlement;
import village.personnages.creatures.Lycanthropes;

public class Colonie {

    private List<Meute> meutes;
    private List<Lycanthropes> solitaires;
    private boolean saisonDesAmours;

    public Colonie() {
        this.meutes = new ArrayList<>();
        this.solitaires = new ArrayList<>();
        this.saisonDesAmours = false;
    }

    public void ajouterMeute(Meute m) {
        if (m != null && !meutes.contains(m)) {
            meutes.add(m);
        }
    }

    public void ajouterSolitaire(Lycanthropes l) {
        if (l != null && l.getMeute() == null && !solitaires.contains(l)) {
            solitaires.add(l);
        }
    }

    public void afficherTousLesLycanthropes() {
        System.out.println("\n================ ÉTAT DE LA COLONIE ================");
        for (Meute m : meutes) {
            m.afficherCaracteristiques();
        }
        System.out.println("\n--- Solitaires (" + solitaires.size() + ") ---");
        for (Lycanthropes s : solitaires) {
            s.afficherCaracteristiques();
            System.out.println();
        }
    }

    public void verifierCreationNouvelleMeute() {
        Lycanthropes maleSolitaire = null;
        Lycanthropes femelleSolitaire = null;

        for (Lycanthropes s : solitaires) {
            if ("M".equals(s.getSexe()) && maleSolitaire == null) maleSolitaire = s;
            if ("F".equals(s.getSexe()) && femelleSolitaire == null) femelleSolitaire = s;
        }

        if (maleSolitaire != null && femelleSolitaire != null) {
            List<Lycanthropes> fondateurs = new ArrayList<>();
            fondateurs.add(maleSolitaire);
            fondateurs.add(femelleSolitaire);
            Meute nouvelleMeute = new Meute("Meute_" + (meutes.size() + 1), fondateurs);
            meutes.add(nouvelleMeute);
            solitaires.remove(maleSolitaire);
            solitaires.remove(femelleSolitaire);
            System.out.println("\n>>> Une nouvelle meute a été créée : " + nouvelleMeute.getNom() + " avec " + maleSolitaire.getNom() + " et " + femelleSolitaire.getNom() + " comme fondateurs. <<<");
        }
    }

    public void passerIntervalleTemps() {
        Random random = new Random();
        saisonDesAmours = random.nextBoolean();
        System.out.println("\n>>> Nouvel intervalle dans la colonie (Saison des amours : " + saisonDesAmours + ") <<<");

        verifierCreationNouvelleMeute();

        for (Meute m : meutes) {
            if (saisonDesAmours) {
                m.lancerReproduction();
            }

            List<Lycanthropes> membres = new ArrayList<>(m.getMembres());
            if (membres.size() >= 2) {
                Lycanthropes agresseur = membres.get(random.nextInt(membres.size()));
                Lycanthropes cible = membres.get(random.nextInt(membres.size()));
                agresseur.tenterDomination(cible);
            }

            m.decroitreRangsNaturellement();
            m.declarerOmegas();

            for (Lycanthropes l : new ArrayList<>(m.getMembres())) {
                if (random.nextInt(100) < 20) {
                    if (l.getCategorieAge() == CategorieAge.JEUNE) l.setCategorieAge(CategorieAge.ADULTE);
                    else if (l.getCategorieAge() == CategorieAge.ADULTE) l.setCategorieAge(CategorieAge.VIEUX);
                }

                if (random.nextInt(100) < 25) {
                    Hurlement h = l.hurler(TypeHurlement.APPARTENANCE);
                    for (Lycanthropes autre : m.getMembres()) {
                        autre.entendreHurlement(h);
                    }
                }

                if (random.nextInt(100) < 10) {
                    l.transformerEnHumain();
                }
            }
        }
    }

    public static void main(String[] args) {
        Colonie colonie = new Colonie();

        Lycanthropes l1 = new Lycanthropes("Fenrir", "M", 35, CategorieAge.ADULTE, 80, 1.3);
        Lycanthropes l2 = new Lycanthropes("Luna", "F", 30, CategorieAge.ADULTE, 70, 1.1);
        Lycanthropes l3 = new Lycanthropes("Brog", "M", 25, CategorieAge.ADULTE, 55, 1.4);
        Lycanthropes l4 = new Lycanthropes("Nyx", "F", 12, CategorieAge.JEUNE, 25, 1.0);

        List<Lycanthropes> fondateurs = List.of(l1, l2, l3, l4);
        Meute meuteNord = new Meute("Crocs du Nord", fondateurs);
        colonie.ajouterMeute(meuteNord);

        colonie.ajouterSolitaire(new Lycanthropes("Shadow", "M", 28, CategorieAge.ADULTE, 65, 1.2));
        colonie.ajouterSolitaire(new Lycanthropes("Freya", "F", 26, CategorieAge.ADULTE, 60, 1.1));

        for (int tour = 1; tour <= 3; tour++) {
            colonie.afficherTousLesLycanthropes();
            colonie.passerIntervalleTemps();
        }
    }
}