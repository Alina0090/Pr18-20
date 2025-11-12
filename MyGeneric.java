public class MyGeneric<T extends Comparable<T>, V extends Animal & Serializable, K> {// Т рквлизует интерфейс Comparable
    private T comparand; //поле
    private V animal; //тоже поле
    private K prostoK;
    public MyGeneric(T new_comparand, V new_animal, K new_prostoK){
        this.animal = new_animal;
        this.comparand = new_comparand;
        this.prostoK = new_prostoK;
    }
    public T getComparand(){
        return comparand;
    }
    public V getAnimal(){
        return animal;
    }
    public K getProstoK(){
        return prostoK;
    }
    public void WriteTypes(){
        System.out.println(comparand.getClass().getName()); //возвращает класс переменной и имя класса переменной
        System.out.println(animal.getClass().getName());
        System.out.println(prostoK.getClass().getName());
    }
}
