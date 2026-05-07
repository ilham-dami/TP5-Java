package partie2;

public class LectureFichierService {

    public void lireFichier(String nomFichier)
            throws FichierIntrouvableException {

        if (!nomFichier.equals("data.txt")) {

            throw new FichierIntrouvableException("Fichier introuvable : " + nomFichier);
        }

        System.out.println("Lecture du fichier réussie.");
    }
}

