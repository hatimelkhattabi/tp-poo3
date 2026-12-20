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

    public static int nombreComptes() {
    return prochainNumero - 1;
        }

    public static Compte depuisLigneCsv(String ligne) {
    String[] champs = ligne.split(";");

    if (champs.length != 2) {
        throw new IllegalArgumentException("ligne mal formee : " + ligne);
    }

    String titulaire = champs[0];
    double solde;

    try {
        solde = Double.parseDouble(champs[1]);
    } catch (NumberFormatException e) {
        throw new IllegalArgumentException("solde non numerique : " + champs[1]);
    }

    return new Compte(titulaire, solde);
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

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "Compte %d (%s) : %.2f",
                             numero, titulaire, solde);
    }
}

public class Exercice4 {
    public static void main(String[] args) {
        String[] lignes = {
            "Youssef;250.0",
            "Salma;80.5",
            "Karim;abc",
            "Hind"
        };

        for (String ligne : lignes) {
            try {
                System.out.println(Compte.depuisLigneCsv(ligne));
            } catch (IllegalArgumentException e) {
                System.out.println("Rejet : " + e.getMessage());
            }
        }

        System.out.println("Comptes crees : " + Compte.nombreComptes());
    }
}