package Java_lab2_oop;

public class Employee extends Person {
    private String position;
    private String company;
    private Car car;

    private static int counter = 0;

    {
        System.out.println("Ініціалізація об'єкта Employee:");
        this.position = "Junior Developer";
        this.company = "Unemployed";
        this.car = new Car();
        counter++;
    }

    public Employee() { super(); }

    public Employee(String firstname, String lastname, int age, Gender gender, Location location,
                    String position, String company, Car car) {
        super(firstname, lastname, age, gender, location);
        this.position = position;
        this.company = company;
        this.car = car;
    }

    public static void showCounter() {
        System.out.println("Кількість створених об'єктів Employee: " + counter);
    }

    @Override
    public void getOccupation() {
        System.out.println(sayName() + " є Співробітником у компанії '" + company + "' на позиції: " + position + ".");
    }

    public void getCarInfo() {
        if (car != null) {
            System.out.println(sayName() + " їздить на авто " + car.getBrand());
        } else {
            System.out.println(sayName() + " не має службового авто.");
        }
    }

    public void calculateSalary(double baseSalary, int hours) {
        double total = baseSalary * hours;
        System.out.println(sayName() + ", ваш місячний дохід: " + total + " грн.");
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
}