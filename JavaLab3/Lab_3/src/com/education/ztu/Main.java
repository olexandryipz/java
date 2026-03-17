package com.education.ztu;

import com.education.ztu.game.Employee;
import com.education.ztu.game.Participant;
import com.education.ztu.game.Team;

public class Main {

    public static void main(String[] args) {
        System.out.println("Клонування та Порівняння Об'єктів");

        Employee employee1 = new Employee("Andriy", 28);
        Team<Employee> employeeTeam = new Team<>("Robotyagi");
        employeeTeam.addNewParticipant(employee1);

        System.out.println("\n1. toString():");
        System.out.println("Original Employee: " + employee1);

        Participant clonedEmployee = employee1.clone();
        System.out.println("\n2. Клонування Participant (поверхневе):");
        System.out.println("Original: " + employee1);
        System.out.println("Cloned:   " + clonedEmployee);

        clonedEmployee.setName("Oleh");
        System.out.println("After changing clone name:");
        System.out.println("Original: " + employee1);
        System.out.println("Cloned:   " + clonedEmployee);

        System.out.println("\n3. hashCode() та equals():");
        Participant employee2 = new Employee("Andriy", 28);

        System.out.println("employee1 == employee2 (різні об'єкти): " + (employee1 == employee2));
        System.out.println("employee1.equals(employee2) (однакові значення): " + employee1.equals(employee2));
        System.out.println("employee1.hashCode(): " + employee1.hashCode());
        System.out.println("employee2.hashCode(): " + employee2.hashCode());

        Team<Employee> deepClonedTeam = Team.deepClone(employeeTeam);
        System.out.println("\n4. Глибоке клонування Team:");

        deepClonedTeam.getParticipants().get(0).setName("DeepClone Andriy");

        System.out.println("Original Team Participant: " + employeeTeam.getParticipants().get(0));
        System.out.println("Cloned Team Participant:   " + deepClonedTeam.getParticipants().get(0));
    }
}