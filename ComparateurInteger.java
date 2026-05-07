package partie3;

public class ComparateurInteger implements Comparateur<Integer> {

 
    public int comparer(Integer a, Integer b) {

        return Integer.compare(a, b);
    }
}
