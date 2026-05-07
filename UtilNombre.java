package partie3;

import java.util.List;


public class UtilNombre {

    public void afficherNombres(
            List<? extends Number> liste) {

        for (Number nombre : liste) {

            System.out.println(nombre);
        }
    }
}
