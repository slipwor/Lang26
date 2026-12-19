package com.company;
//Возникновение исключительной ситуации без обработки при помощи try{} и catch{}
public class pr002 {
    public static void main(String[] args) {
        int[] nums = new int[4];
        System.out.println("Перед генерацией исключения");
        nums[7] = 10;
        System.out.println("Не отображается при возникновении исключения");
        System.out.println("Индекс за пределами границ массива");
        System.out.println("Выполняется после оператора catch");
    }
}
