package com.education.ztu.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Team<T extends Participant> {
    private String name;
    private List<T> participants = new ArrayList<>();

    public Team(String name) {
        this.name = name;
    }

    public void addNewParticipant(T participant) {
        participants.add(participant);
        System.out.println("To the team " + name + " was added participant " + participant.getName());
    }

    public void playWith(Team<T> team) {
        String winnerName;
        Random random = new Random();
        int i = random.nextInt(2);
        if(i == 0) {
            winnerName = this.name;
        } else {
            winnerName = team.name;
        }
        System.out.println("The team " + this.name + " plays with " + team.name);
        System.out.println("The team " + winnerName + " is winner!");
    }

    public static <T extends Participant> Team<T> deepClone(Team<T> originalTeam) {
        Team<T> clonedTeam = new Team<>(originalTeam.getName());
        List<T> clonedParticipants = new ArrayList<>();

        for (T participant : originalTeam.getParticipants()) {
            T clonedParticipant = (T) participant.clone();
            clonedParticipants.add(clonedParticipant);
        }

        clonedTeam.setParticipants(clonedParticipants);
        return clonedTeam;
    }

    public String getName() {
        return name;
    }

    public List<T> getParticipants() {
        return participants;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParticipants(List<T> participants) {
        this.participants = participants;
    }
}