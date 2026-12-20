import java.util.*;

class Compte {
    private static int prochainNumero = 1; // attribut de classe : partage
    private final int numero;
    private final String titulaire;
    private double solde;

    public Compte(String titulaire, double soldeInitial) {
    if (titulaire.isBlank()) {
        throw new IllegalArgumentException("titulaire vide");
    }

    if (soldeInitial < 0) {
        throw new IllegalArgumentException("solde initial negatif");
    }

    this.numero = prochainNumero++;
    this.titulaire = titulaire;
    this.solde = soldeInitial;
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

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "Compte %d (%s) : %.2f", numero, titulaire, solde);
    }
}

public class Exercice2 {
    public static void main(String[] args) {
        Compte a = new Compte("Amina", 100.0);

        try {
            new Compte(" ", 50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            new Compte("Karim", -10.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        Compte b = new Compte("Youssef", 250.0);

        System.out.println(a);
        System.out.println(b);
    }
}