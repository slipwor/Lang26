import java.nio.file.attribute.UserDefinedFileAttributeView;

public class ExcDemo {
    public static void main(String args[]) {
        //System.out.println("Абвгдежзик");

        //Вызов метода с повторной генерацией исключений
        /*
        try {
            Rethrow.genException();
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Перехвачено повторно сгенерированное исключение.");
            System.out.println("Выходим из программы");
        }


        //Демонстрация использования методов класса Trowable
        try {
            ExcTest.genException();
        }
        catch (ArrayIndexOutOfBoundsException exc) {
            System.out.println("Стандартное сообщение: ");
            System.out.println(exc);
            System.out.println("\nТрассировка стека");
            exc.printStackTrace();
        }
        System.out.println("После оператора catch");



        //Использование блока finally
        for(int i=0; i<3; i++) {
            seFinally.genException(i);
            System.out.println();
        }



        //Конструкция throws
        char ch;

        try {
            ch = prompt("Введите символ");
        }
        catch (java.io.IOException exc) {
            System.out.println("Перехвачено исключение ввода-вывода");
            ch = 'X';
        }
        System.out.println("Введен символ: " + ch);



        //Множественный перехват разных исключений при помощи одного catch
        int a=88, b=0;
        int result;
        char[] chars = {'A', 'B', 'C'};
        for(int i=0; i<3; i++) {
            try {
                if(i==0)
                    result=a/b; //Генерируем арифметическое исколючение
                else
                    chars[5] = 'X'; //Генерируется исключение, связанное с выходом за границы массива
            }
            catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
                System.out.println("Перехвачено исключение: " + e);
            }
            System.out.println("Значение i: " + i);
        }
        System.out.println("Программа вышла из цикла");



        //Создание подклассов Exception
        int[] arr1 = {4, 8, 15, 32, 64, 128, 256, 512};
        int[] arr2 = {2, 0, 4, 4, 0, 8};
        for (int i = 0; i < arr1.length; i++) {
            try {
                if ((arr1[i] % 2) != 0)
                    throw new NonIntResultException(arr1[i], arr2[i]);
                System.out.println(arr1[i] + " / " + arr2[i] + " равно " + arr1[i] / arr2[i]);
            } catch (ArithmeticException exc) {
                System.out.println("Некорректная операция деления на ноль");
            } catch (ArrayIndexOutOfBoundsException exc) {
                System.out.println("Выход индекса за границы массива arr2");
            } catch (NonIntResultException exc) {
                System.out.println(exc);
            }
        }

         */

        //Добавление исключений в класс очереди
        FixedQueue q = new FixedQueue(10);
        char ch;
        int i;
        try {
            for (i=0; i<11; i++) {
                System.out.println("Попытка сохранения: " + (char) ('A' + i));
                q.put((char) ('A' + i));
                System.out.println();
            }
        }
        catch (QueueFullException exc) {
            System.out.println(exc);
        }
        System.out.println();
        try {
            for (i=0; i<11; i++) {
                System.out.print("Извлечение очередного символа: ");
                ch = q.get();
                System.out.println(ch);
            }
        }
        catch (QueueEmptyException exc) {
            System.out.println(exc);
        }
    }
    //Метод для демонстрации использования throws
    public static char prompt(String str)
        throws java.io.IOException {

        System.out.println(str + ": ");
        return (char) System.in.read();
    }
}
