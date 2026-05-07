package partie3;

public class Main_1 {

    public void executer() {

        // Boite String
        Boite<String> boiteTexte =
                new Boite<>();

        boiteTexte.setContenu(
                "Bonjour");

        System.out.println(
                "Contenu String : "
                        + boiteTexte.getContenu());

        // Boite Integer
        Boite<Integer> boiteNombre =
                new Boite<>();

        boiteNombre.setContenu(5);

        System.out.println(
                "Contenu Integer : "
                        + boiteNombre.getContenu());
    }

    public static void main(String[] args) {

        Main_1 app =
                new Main_1();

        app.executer();
    }
}