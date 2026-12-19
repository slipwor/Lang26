public class Gen <T> {
    T ob;
    //Конструктор объекта обобщённого типа
    Gen(T o) {
        ob = o;
    }
    //Методы обобщённого класса
    //Возврат объекта
    T getOb() {
        return ob;
    }
    //Отображение типа T
    void showTypes() {
        System.out.println("Тип T: " + ob.getClass().getName());
    }

}
