package Java_lab2_oop;

public abstract class Person implements Human {
    protected String firstname;
    protected String lastname;
    private int age;
    private Gender gender;
    private Location location;

    public static int counter = 0;

    {
        System.out.println("\nІніціалізація об'єкта Person:");
        this.firstname = "Anon";
        this.lastname = "User";
        this.age = 0;
        this.gender = Gender.UNKNOWN;
        this.location = Location.UNKNOWN;
        counter++;
    }

    public Person() {}

    public Person(String firstname, String lastname, int age, Gender gender, Location location) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.gender = gender;
        this.location = location;
    }

    public static void showCounter() {
        System.out.println("Загальна кількість створених об'єктів Person: " + counter);
    }

    public abstract void getOccupation();

    @Override
    public String fullInfo() {
        return "Повне ім'я: " + sayName() +
                ", Вік: " + age +
                ", Стать: " + gender +
                ", Місцезнаходження: " + location;
    }

    @Override
    public String sayName() {
        return this.firstname + " " + this.lastname;
    }

    @Override
    public void sayAge() {
        System.out.println(sayName() + " має вік: " + this.age + " років.");
    }

    @Override
    public void sayLocation() {
        System.out.println(sayName() + " проживає у: " + this.location + ".");
    }

    @Override
    public void sayGender() {
        System.out.println(sayName() + " має стать: " + this.gender + ".");
    }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }
    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
}