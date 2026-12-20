import java.util.*;

class Compte {
    private static int prochainNumero = 1;
    private final int numero;
    private final String titulaire;
    private double solde;

    public Compte(String titulaire, double soldeInitial) {
        if (titulaire == null || titulaire.isBlank()) {
            throw new IllegalArgumentException("titulaire vide");
        }

        if (soldeInitial < 0) {
            throw new IllegalArgumentException("solde initial negatif");
        }

        this.numero = prochainNumero++;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
    }

    private Compte(Compte autre) {
        // Copie : MEME numero
        this.numero = autre.numero;
        this.titulaire = autre.titulaire;
        this.solde = autre.solde;
    }

    public Compte copieDeSauvegarde() {
        // Photo du compte a un instant
        return new Compte(this);
    }

    public static int nombreComptes() {
        return prochainNumero - 1;
    }

    public static Compte depuisLigneCsv(String ligne) {
        String[] champs = ligne.split(";");

        if (champs.length != 2) {
            throw new IllegalArgumentException("ligne mal formee : " + ligne);
        }

        double solde;

        try {
            solde = Double.parseDouble(champs[1]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("solde non numerique : " + champs[1]);
        }

        return new Compte(champs[0], solde);
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }

    public void deposer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant invalide");
        }
        solde = solde + montant;
    }

    public void retirer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant invalide");
        }

        if (montant > solde) {
            throw new IllegalArgumentException("solde insuffisant");
        }

        solde = solde - montant;
    }

    // A COMPLETER : redefinir public boolean equals(Object o)
    // egaux si meme numero

    // A COMPLETER : redefinir public int hashCode()
    // empreinte du numero (Integer.hashCode)

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "Compte %d (%s) : %.2f",
                             numero, titulaire, solde);
    }
}

public class Exercice5 {
    public static void main(String[] args) {
        Compte a = new Compte("Amina", 100.0);
        Compte b = a; // alias : meme objet
        Compte c = new Compte("Amina", 100.0); // autre compte
        Compte d = a.copieDeSauvegarde(); // autre objet, meme numero

        System.out.println("a/b : meme objet = " + oui(a == b)
                + ", egaux = " + oui(a.equals(b)));

        System.out.println("a/c : meme objet = " + oui(a == c)
                + ", egaux = " + oui(a.equals(c)));

        System.out.println("a/d : meme objet = " + oui(a == d)
                + ", egaux = " + oui(a.equals(d)));

        Set<Compte> ensemble = new HashSet<>(List.of(a, c));

        ensemble.add(b);
        ensemble.add(d);

        System.out.println("Ensemble {a, b, c, d} : "
                + ensemble.size() + " comptes");
    }

    static String oui(boolean b) {
        return b ? "oui" : "non";
    }
}