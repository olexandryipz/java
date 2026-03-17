package Java_lab2_oop;

public class Teacher extends Person {
    private String subject;
    private Car car;

    private static int counter = 0;

    {
        System.out.println("Ініціалізація об'єкта Teacher:");
        this.subject = "Math";
        this.car = new Car();
        counter++;
    }

    public Teacher() { super(); }

    public Teacher(String firstname, String lastname, int age, Gender gender, Location location,
                   String subject, Car car) {
        super(firstname, lastname, age, gender, location);
        this.subject = subject;
        this.car = car;
    }

    public static void showCounter() {
        System.out.println("Кількість створених об'єктів Teacher: " + counter);
    }

    @Override
    public void getOccupation() {
        System.out.println(sayName() + " є Вчителем і викладає: " + subject + ".");
    }

    public void showCar() {
        System.out.println(sayName() + " має авто: " + car.getBrand() + ".");
        System.out.println("Статус двигуна: " + (car.isEngineRunning() ? "Працює" : "Вимкнений"));
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
}