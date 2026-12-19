class A{

}
class B extends A {

}
class C extends A{

}
class D{

}
public class Pr13 {
    public static void main(String[] args){
        /*
        //Обобщение
        Gen<Integer> iOb;
        //создание объектов Gen<Integer>
        iOb = new Gen<Integer>(88);
        //Отображаем тип данных, используемых iOb
        iOb.showTypes();
        //Получаем значение iOb
        int v = iOb.getOb();
        System.out.println("Значение из iOb: " + v);
        System.out.println();

        System.out.println("\n\n");
        //Создание объекта Gen<String>
        Gen<String> strOb = new Gen<String>("Проверка работы обобщения");
        //Отображаем тип данных, используемых strOb
        strOb.showTypes();
        //Получаем значение srtOb
        String str = strOb.getOb();
        System.out.println("Значение: " + str);

        //Создаём новые объекты
        TwoGen<Integer, String> tgObj = new TwoGen<Integer, String>(88,"Обобщения");
        //Отображение типов
        tgObj.showTypes();
        int v1 = tgObj.getOb1();
        System.out.println("Значение 1: " +v1);
        String str1 = tgObj.getOb2();
        System.out.println("Значение 2: " + str1);

        //Создаём объект типа Integer
        NumericFns<Integer> iOb = new NumericFns<Integer>(5);
        System.out.println("Обратная величина iOb: " + iOb.obrV());
        System.out.println("Дробная часть iOb: " + iOb.drV());
        System.out.println();
        //Создаём объект типа Double
        NumericFns<Double> dOb = new NumericFns<Double>(5.5);
        System.out.println("Обратная величина dOb: " + dOb.obrV());
        System.out.println("Дробная часть dOb: " + dOb.drV());
        System.out.println("\n\n");

        //Ошибное использование типа данных String
        //NumericFns<String> strOb = new NumericFns<String>("Неверное использоване типа \"String\"");
        Pair<Integer, Integer> x = new Pair<Integer, Integer>(1, 1);
        x.showTypes();
        x.test();
        System.out.println("\n\n");
        Pair<Number, Double> y = new Pair<Number, Double>(1, 1.0);
        y.showTypes();
        y.test();
        System.out.println("\n\n");
        Pair<String, String> str = new Pair<String, String>("", "Строка");
        str.showTypes();
        str.test();
        System.out.println("\n\n");
        //Использование подстановочного знака в методе NumericFns1.abcEqual(...)
        NumericFns1<Integer> iOb1 = new NumericFns1<Integer>(6);
        NumericFns1<Double> dOb1 = new NumericFns1<Double>(-6.0);
        NumericFns1<Long> lOb1 = new NumericFns1<Long>(5L);
        System.out.println("Сравнение iOb1 и dOb1: ");
        if (iOb1.absEqual(dOb1))
            System.out.println("Абсолютные знаечения одинаковы");
        else
            System.out.println("Абсолютные значения отличаются");
        System.out.println();

        System.out.println("Сравнение iOb1 и lOb1: ");
        if (iOb1.absEqual(lOb1))
            System.out.println("Абсолютные знаечения одинаковы");
        else
            System.out.println("Абсолютные значения отличаются");
        System.out.println();

        A a = new A();
        B b = new B();
        C c = new C();
        D d = new D();

        Gen<A> w = new Gen<A>(a);
        Gen<B> w1 = new Gen<B>(b);
        Gen<C> w2 = new Gen<C>(c);
        Gen<D> w3 = new Gen<D>(d);

        test(w);
        test(w1);
        test(w2);
        //Вызов метода test  параметром w3 не допускается. так как объект не относится к классу с ограниченным типом данных (<? extends A>)
        //test(w3);

        //Для установления верхней границы аргумента с подстановочным знаком используется extends:
        //<? extends суперкласс>
        //Для нижней границы используется super:
        //<? super подкласс>


        Integer[] nums = {1,2,3,4,5};
        Integer[] nums2 = {1,2,3,4,5};
        Integer[] nums3 = {1,2,7,4,5};
        Integer[] nums4 = {1,2,7,4,5,6};
        //Попарная проверка массива на эквивалентность
        if(arraysEqual(nums, nums))
            System.out.println("nums совпадает с nums");
        if(arraysEqual(nums, nums2))
            System.out.println("nums совпадает с nums2");
        if(arraysEqual(nums, nums3))
            System.out.println("nums совпадает с nums3");
        if(arraysEqual(nums, nums4))
            System.out.println("nums совпадает с nums4");

        Summation ob = new Summation(4.0);
        System.out.println("Сумма целых чисел от 0 до 4: " + ob.getSum());

        Integer[] x = {1,2,3};
        Test_contain<Integer> ob = new Test_contain<Integer>(x);
        if(ob.contains(2))
            System.out.println("Число 2 содержится в ob");
        if(ob.contains(5))
            System.out.println("Число 5 содержится в ob");
        //Применение метода с типом данных Double не пройдет компиляцию
      //  if(ob.contains(2.0))
         //   System.out.println("Число 2.0 содержится в ob");


        Integer[] iStore = new Integer[10];
        GenQueue<Integer> q = new GenQueue<Integer>(iStore);
        Integer iVal;
        System.out.println("Демонстрация работы очереди элементов Integer");
        try {
            for (int i=0; i<5; i++) {
                System.out.println("Добавление " + i + " в очередь q");
                q.put(i);
            }
        }
        catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();
        try {
            for (int i=0; i<5; i++) {
                iVal = q.get();
                System.out.print("Получение элемента Integer из очереди q: ");
                System.out.println(iVal);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }
        System.out.println();

        //Очередь из элементов типа Double
        Double[] dStore = new Double[10];
        GenQueue<Double> q2 = new GenQueue<Double>(dStore);
        Double dVal;
        System.out.println("Демонстрация работы очереди элементов Double");
        try {
            for (int i=0; i<5; i++) {
                System.out.println("Добавление " + (double)i/2 + " в очередь q2");
                q2.put((double)i/2);
            }
        }
        catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();
        try {
            for (int i=0; i<5; i++) {
                dVal = q2.get();
                System.out.print("Получение элемента Double из очереди q2: ");
                System.out.println(dVal);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }
        System.out.println();
        //Очередь из элементов String
        String[] strStore = new String[10];
        GenQueue<String> q3 = new GenQueue<String>(strStore);
        String strVal;
        String str = "Строка ";
        System.out.println("Демонстрация работы очереди элементов String");
        try {
            for (int i=0; i<5; i++) {
                System.out.println("Добавление " + str + i + " в очередь q3");
                q3.put(str + i);
            }
        }
        catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();
        try {
            for (int i=0; i<5; i++) {
                strVal = q3.get();
                System.out.print("Получение элемента String из очереди q3: ");
                System.out.println(strVal);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }
        System.out.println();


        Gen<Integer> iOb;
        //создание объектов Gen<Integer>
        iOb = new Gen<Integer>(88);
        //Отображаем тип данных, используемых iOb
        iOb.showTypes();
        //Получаем значение iOb
        int v = iOb.getOb();
        System.out.println("Значение из iOb: " + v);
        System.out.println();

        System.out.println("\n\n");
        //Создание объекта Gen<String>
        Gen<String> strOb = new Gen<String>("Проверка работы обобщения");
        //Отображаем тип данных, используемых strOb
        strOb.showTypes();
        //Получаем значение srtOb
        String str = strOb.getOb();
        System.out.println("Значение: " + str);

        //Создание низкоуровнеого объекта класса Gen
        Gen raw = new Gen(98.9);
        double d = (Double) raw.getOb();
        System.out.println("Значение d: " + d);

        //Пример неправильного приведения типов при использовании низкоуровневого объекта:
        //int i = (Integer) raw.getOb();
        strOb = raw;
        //String str1 = strOb.getOb();
        raw = iOb;
        int i1= (Integer) raw.getOb();
        //d = (Double) raw.getOb();

         */
        
    }
    //Метод для демонстрации использования обобщёных методов
    static <T extends Comparable<T>, V extends T> boolean arraysEqual(T[] x, V[] y) {
        if (x.length != y.length) return false;
        for(int i=0; i<x.length; i++)
            if(!x[i].equals((y[i])))
                return false;
        return true;
    }
    //Метод для демонстрации ограничений типов с использованием подстановочного знака
    static void test(Gen<? extends A> o) {
        System.out.println("Тип объекта совместим с классом A");
    }
}
