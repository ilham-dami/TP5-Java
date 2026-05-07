package partie3;


public class CalculGenerique {

  
    public static <T extends Number>
    double somme(T a, T b) {

        return a.doubleValue() + b.doubleValue();
    }
}