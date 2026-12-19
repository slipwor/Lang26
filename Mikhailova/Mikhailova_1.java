import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Mikhailova_1 {
    public static void main (String args[]) {
        Predicate<Integer> five = n -> (n%5)==0;
        if(five.test(25))
            System.out.println("Число 25 делится на 5 ");
        else
            System.out.println("Число 25 не делится на 5 ");
    }
}
