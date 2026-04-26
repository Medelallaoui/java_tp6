package tp6;

import java.util.*;

public class Biblio {
    public static void main(String[] args) {

        ArrayList<Livre> livres = new ArrayList<>();

        livres.add(new Livre("Java"));
        livres.add(new Livre("Python"));

        System.out.println(livres);
    }
}
