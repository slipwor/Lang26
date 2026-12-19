package com.company;
//Возникновение и перехват исключения ArrayIndexOutOfBoundsException
public class pr003 {
    public static void main(String[] args) {
        int[] nums = new int[4];
        try {
            System.out.println("Перед генерацией исключения");
            //Генерируем исключение, связанное с выходом за границы массива
            nums[2] = 10;
            System.out.println("Не отображается при возникновении исключения");

        }
        // write your code here
        catch (ArrayIndexOutOfBoundsException exc) {
            //Перехват исключния
            System.out.println("Индекс за пределами границ массива");
        }
        System.out.println("Выполняется после оператора catch");
    }
}
