package tp6;

class Client {
    int numero;
    String nom;

    public Client(int n, String nom) {
        this.numero = n;
        this.nom = nom;
    }

    public String toString() {
        return numero + " - " + nom;
    }
}
