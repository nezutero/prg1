public class Exe3 {
    public static void main(String[] args) {
    }

    public static int nbreCarre(int nbre) {
        return nbre * nbre;
    }

    public static double surfaceCercle(double rayon) {
        return rayon * rayon * 3.14;
    }

    public static double surfaceCouronne(double rayonInterieur, double rayonExterieur) {
        if (!(rayonInterieur <= rayonExterieur)) {
            System.err.println("Error: rayonInterieur doit etre plus petit que le rayonExterieur");
            return 0;
        }

        double surfaceRayonInterieur = surfaceCercle(rayonInterieur);
        double surfaceRayonExterieur = surfaceCercle(rayonExterieur);

        return surfaceRayonExterieur - surfaceRayonInterieur;
    }
}
