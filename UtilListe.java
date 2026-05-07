package partie3;

import java.util.List;


public class UtilListe {

 
    public void afficherListe(
            List<?> liste) {

        for (Object element : liste) {

            System.out.println(element);
        }
    }
}
