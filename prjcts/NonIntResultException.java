public class NonIntResultException extends Exception {
    int n;
    int d;
    NonIntResultException(int i, int j) {
        n=i;
        d=j;
    }
    public  String toString() {
        return "Результат " + n + " / " + d + " - не целое число";
    }
}
