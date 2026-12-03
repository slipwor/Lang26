public class ExcTest {
    static void genException() {
        int[] numbers = new int[4];
        System.out.println("Перед генерацией исключения");
        //Генерация исключения
        numbers[10] = 11;
    }

}
