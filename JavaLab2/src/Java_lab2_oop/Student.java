package Java_lab2_oop;

public class Student extends Person {
    private String course;
    private String speciality;
    private String university;

    private static int counter = 0;

    {
        System.out.println("Ініціалізація об'єкта Student:");
        this.course = "1st";
        this.speciality = "IT";
        this.university = "Unknown University";
        counter++;
    }

    public Student() {
        super();
    }

    public Student(String firstname, String lastname, int age, Gender gender, Location location,
                   String course, String speciality, String university) {
        super(firstname, lastname, age, gender, location);
        this.course = course;
        this.speciality = speciality;
        this.university = university;
    }

    public static void showCounter() {
        System.out.println("Кількість створених об'єктів Student: " + counter);
    }

    @Override
    public void getOccupation() {
        System.out.println(sayName() + " є Студентом " + course + " курсу, спеціальність: " + speciality + ".");
    }

    public int getCourseValue() {
        try {
            return Integer.parseInt(course.replaceAll("\\D+", ""));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override
    public String fullInfo() {
        return super.fullInfo() +
                ", Університет: " + university +
                ", Спеціальність: " + speciality +
                ", Курс: " + course;
    }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public String getSpeciality() { return speciality; }
    public void setSpeciality(String speciality) { this.speciality = speciality; }
    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }
}