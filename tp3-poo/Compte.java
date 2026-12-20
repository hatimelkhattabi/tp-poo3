class Compte {
    private double solde;

    public void deposer(double montant) {
        if (montant <=0) {
            throw new IllegalArgumentException("montant invalide");
        }
        solde += montant;
    }
    public double getSolde() {
        return solde;
    }
}