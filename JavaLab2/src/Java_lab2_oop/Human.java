package Java_lab2_oop;

public interface Human {
    void sayAge();
    void sayLocation();
    void sayGender();
    String sayName();

    default String fullInfo() {
        return "Я є об'єктом, що імплементує інтерфейс Human.";
    }
}