import java.util.*;

class Compte {
    private String titulaire; 
    private double solde;

    public Compte(String titulaire, double soldeInitial) {
        this.titulaire = titulaire;
        this.solde = soldeInitial;
    }

    public void deposer(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("montant invalide");
        }
        solde += montant;
    }

    public void retirer(double montant) {
    if (montant <= 0) {
        throw new IllegalArgumentException("montant invalide");
    }

    if (montant > solde) {
        throw new IllegalArgumentException("solde insuffisant");
    }

    solde -= montant;
}

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "Compte (%s) : %.2f", titulaire, solde);
    }
}

public class Exercice1 {
    public static void main(String[] args) {
    Compte c = new Compte("Amina", 100.0);

    c.deposer(50);
    c.retirer(30);

    System.out.println(c);

    try {
        c.retirer(500);
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    }

    try {
        c.deposer(-5);
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    }

    System.out.println(c);
    c.solde = -500;
}
}