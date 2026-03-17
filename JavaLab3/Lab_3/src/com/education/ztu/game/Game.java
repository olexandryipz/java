package com.education.ztu.game;

public class Game {
    public static void main(String[] args) {
        System.out.println("Демонстрація Generics");

        Schoolar schoolar1 = new Schoolar("Ivan", 13);
        Schoolar schoolar2 = new Schoolar("Mariya", 15);
        Student student1 = new Student("Mykola", 20);
        Employee employee1 = new Employee("Andriy", 28);

        Team<Schoolar> scollarTeam = new Team<>("Dragon");
        scollarTeam.addNewParticipant(schoolar1);
        scollarTeam.addNewParticipant(schoolar2);

        Team<Schoolar> scollarTeam2 = new Team<>("Rozumnyky");
        scollarTeam2.addNewParticipant(new Schoolar("Sergiy", 12));

        Team<Employee> employeeTeam = new Team<>("Robotyagi");
        employeeTeam.addNewParticipant(employee1);

        System.out.println("\nДемонстрація ігор");

        scollarTeam.playWith(scollarTeam2);
    }
}