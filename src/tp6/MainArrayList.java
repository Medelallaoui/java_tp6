package tp6;

import java.util.*;

public class MainArrayList {
    public static void main(String[] args) {

        ArrayList<Etudiant> list = new ArrayList<>();

        list.add(new Etudiant(1, "Ali", 12));
        list.add(new Etudiant(2, "Sara", 15));
        list.add(new Etudiant(3, "Omar", 10));
        list.add(new Etudiant(4, "Lina", 17));
        list.add(new Etudiant(5, "Yassine", 13));

        for (Etudiant e : list) {
            System.out.println(e);
        }
    }
}

