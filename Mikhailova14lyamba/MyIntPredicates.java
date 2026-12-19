public class MyIntPredicates {
    //Метод проверки, является ли параметр простым числом
    static boolean isPrime(int n) {
        if(n<2) return false;
        for (int i=2; i<=n/i;i++) {
            if((n%i) ==0)
                return false;
        }
        return true;
    }

    //Метод проверки, является ли параметр чётным числом
    static boolean isEven(int n) {
        return (n%2) ==0;
    }

    //Метод проверки, является ли параметр положительным числом
    static boolean isPositive(int n) {
        return n>0;
    }

    //Метод проверки, деления на 5
    static boolean five(int n) {
        return (n%5)==0;
    }
}
