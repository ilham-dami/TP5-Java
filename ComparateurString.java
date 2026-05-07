package partie3;

public class ComparateurString implements Comparateur<String> {

       public int comparer(String a,String b) {

        return Integer.compare(a.length(), b.length());
    }
}
