package com.education.ztu;

import com.education.ztu.game.Employee;
import com.education.ztu.game.Participant;
import com.education.ztu.game.Schoolar;
import com.education.ztu.game.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {
    public static void main(String[] args) {
        System.out.println("Порівняння");

        List<Participant> allParticipants = new ArrayList<>();
        allParticipants.add(new Schoolar("Sergiy", 12));
        allParticipants.add(new Student("Oleg", 20));
        allParticipants.add(new Employee("Andriy", 28));
        allParticipants.add(new Student("Oleg", 19));
        allParticipants.add(new Employee("Bohdan", 35));

        System.out.println("\nОригінальний список:");
        allParticipants.forEach(System.out::println);

        Collections.sort(allParticipants);
        System.out.println("\n1. Сортування за іменем (Comparable):");
        allParticipants.forEach(System.out::println);

        Comparator<Participant> ageComparator = new Comparator<Participant>() {
            @Override
            public int compare(Participant p1, Participant p2) {
                return Integer.compare(p1.getAge(), p2.getAge());
            }
        };

        allParticipants.sort(ageComparator);
        System.out.println("\n2. Сортування по віку (Anonymous Comparator):");
        allParticipants.forEach(System.out::println);

        Comparator<Participant> priorityComparator = Comparator
                .comparing(Participant::getName)
                .thenComparing(Participant::getAge);

        allParticipants.sort(priorityComparator);
        System.out.println("\n3. Сортування з пріоритетом (Java 8: Ім'я, потім Вік):");
        allParticipants.forEach(System.out::println);
    }
}