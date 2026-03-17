package Java_lab2_oop;

public class Main implements Operation {

    @Override
    public double average(double[] values) {
        if (values == null || values.length == 0) {
            return 0.0;
        }
        double sum = 0;
        for (double val : values) {
            sum += val;
        }
        return sum / values.length;
    }

    public static void main(String[] args) {
        System.out.println("Демонстрація класів:");

        Car teacherCar = new Car("Toyota Camry");
        Car employeeCar = new Car("Tesla Model Y");

        Student anonymousStudent = new Student();

        Teacher teacher1 = new Teacher("Олена", "Іванівна", 45, Gender.FEMALE, Location.KYIV,
                "Фізика", teacherCar);

        Student student1 = new Student("Іван", "Петров", 20, Gender.MALE, Location.RIVNE,
                "3rd", "Computer Science", "КНУ");

        Employee employee1 = new Employee("Віталій", "Ковальчук", 32, Gender.MALE, Location.ZHYTOMYR,
                "Senior QA", "GlobalTech", employeeCar);

        System.out.println("Інформація про об'єкти:");

        System.out.println("\nОб'єкт Teacher:");
        System.out.println("Full Info: " + teacher1.fullInfo());
        teacher1.getOccupation();
        teacher1.showCar();

        teacher1.getCar().getEngine().startEngine();
        teacher1.getCar().getEngine().stopEngine();

        System.out.println("\nОб'єкт Employee:");
        employee1.getOccupation();
        employee1.calculateSalary(500.0, 160);

        System.out.println("Демонстрація оператора instanceof:");

        Person personRef = teacher1;

        System.out.println("personRef є об'єктом Teacher: " + (personRef instanceof Teacher));
        System.out.println("personRef є об'єктом Person: " + (personRef instanceof Person));
        System.out.println("personRef є об'єктом Human: " + (personRef instanceof Human));

        System.out.println("Демонстрація статичних змінних:");

        Person.showCounter();
        Student.showCounter();
        Teacher.showCounter();
        Employee.showCounter();
        Car.showCounter();
    }
}