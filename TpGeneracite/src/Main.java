import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

public class Main {

    public static <T> void afficherListe(List<T> liste) {
        for (int i = 0; i < liste.size(); i++) {
            System.out.println(liste.get(i).toString());
        }
    }

    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> nouvelleListe = new ArrayList<>();
        for (int i = 0; i < liste.size(); i++) {
            T elem = liste.get(i);
            if (critere.test(elem)) {
                nouvelleListe.add(elem);
            }
        }
        return nouvelleListe;
    }

    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        for (T elem : source) {
            destination.add(elem);
        }
    }

    public static void main(String[] args) {
        List<Media> listeMedias = new ArrayList<>();
        Livre livre1 = new Livre("Le Petit Prince", 1943, "Antoine de Saint-Exupery", 96);
        Livre livre2 = new Livre("Clean Code", 2008, "Robert Martin", 464);
        Livre livre3 = new Livre("Apprendre Java", 2018, "Jean Dupont", 320);
        Livre livre4 = new Livre("Les Miserables", 2018, "Victor Hugo", 1200);

        CD cd1 = new CD("Thriller", 1982, "Michael Jackson", 42);
        CD cd2 = new CD("Random Access Memories", 2013, "Daft Punk", 74);
        CD cd3 = new CD("Civilisation", 2021, "Orelsan", 50);

        listeMedias.add(livre1);
        listeMedias.add(livre2);
        listeMedias.add(livre3);
        listeMedias.add(livre4);
        listeMedias.add(cd1);
        listeMedias.add(cd2);
        listeMedias.add(cd3);

        System.out.println("--- Tous les medias ---");
        afficherListe(listeMedias);

        Set<Membre> membres = new HashSet<>();
        Membre m1 = new Membre("Alice", 1);
        Membre m2 = new Membre("Bob", 2);
        Membre m3 = new Membre("Amine", 3);
        Membre m4 = new Membre("Alice", 1);

        membres.add(m1);
        membres.add(m2);
        membres.add(m3);
        membres.add(m4);

        System.out.println("\n--- Liste des membres ---");
        List<Membre> listeMembres = new ArrayList<>(membres);
        afficherListe(listeMembres);

        System.out.println("\n--- Emprunts ---");
        m1.emprunterMedia(livre3);
        m1.emprunterMedia(cd2);
        m2.emprunterMedia(livre1);
        m2.emprunterMedia(cd2);
        m3.emprunterMedia(cd3);

        Map<Membre, List<Media>> emprunts = new HashMap<>();
        emprunts.put(m1, m1.getMediasEmpruntes());
        emprunts.put(m2, m2.getMediasEmpruntes());
        emprunts.put(m3, m3.getMediasEmpruntes());

        System.out.println("\n--- Map des emprunts ---");
        for (Membre m : emprunts.keySet()) {
            System.out.println(m + " : " + emprunts.get(m));
        }

        System.out.println("\n--- Medias apres 2010 ---");
        List<Media> recents = filtrer(listeMedias, m -> m.getAnneePublication() > 2010);
        afficherListe(recents);

        System.out.println("\n--- Membres qui commencent par A ---");
        List<Membre> membresA = filtrer(listeMembres, m -> m.getNom().startsWith("A"));
        afficherListe(membresA);

        Comparator<Media> triMedia = new Comparator<Media>() {
            @Override
            public int compare(Media a, Media b) {
                if (a.getAnneePublication() != b.getAnneePublication()) {
                    return b.getAnneePublication() - a.getAnneePublication();
                }
                return a.getTitre().compareTo(b.getTitre());
            }
        };

        List<Media> mediasTries = new ArrayList<>();
        copierCollection(listeMedias, mediasTries);
        Collections.sort(mediasTries, triMedia);

        System.out.println("\n--- Medias tries par annee decroissante puis titre ---");
        afficherListe(mediasTries);

        Comparator<Livre> triLivre = new Comparator<Livre>() {
            @Override
            public int compare(Livre l1, Livre l2) {
                int res = l1.getAuteur().compareTo(l2.getAuteur());
                if (res != 0) {
                    return res;
                }
                return l1.getTitre().compareTo(l2.getTitre());
            }
        };

        List<Livre> listeLivres = new ArrayList<>();
        listeLivres.add(livre1);
        listeLivres.add(livre2);
        listeLivres.add(livre3);
        listeLivres.add(livre4);
        Collections.sort(listeLivres, triLivre);

        System.out.println("\n--- Livres tries par auteur puis titre ---");
        afficherListe(listeLivres);

        Set<Media> mediasEmpruntesUniques = new HashSet<>();
        for (List<Media> liste : emprunts.values()) {
            for (Media med : liste) {
                mediasEmpruntesUniques.add(med);
            }
        }
        System.out.println("\n--- Medias empruntes sans doublons ---");
        afficherListe(new ArrayList<>(mediasEmpruntesUniques));

        System.out.println("\n--- Uniquement les livres ---");
        List<Media> justeLivres = filtrer(listeMedias, m -> m instanceof Livre);
        afficherListe(justeLivres);

        System.out.println("\n--- Details des medias ---");
        for (int i = 0; i < listeMedias.size(); i++) {
            listeMedias.get(i).afficherDetails();
        }
    }
}
