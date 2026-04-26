package tp6;

import java.util.*;

public class TestSet {
    public static void main(String[] args) {

        HashSet<String> matieres = new HashSet<>();

        matieres.add("Math");
        matieres.add("Physique");
        matieres.add("Math");

        System.out.println(matieres);

        TreeSet<String> tri = new TreeSet<>(matieres);

        System.out.println(tri);
    }
}
