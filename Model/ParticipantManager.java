package EventSphere.Model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import EventSphere.Manager.Participant;

/**
 * ParticipantManager for managing participant registrations and queries
 */
public class ParticipantManager {
    private ArrayList<Participant> participants = new ArrayList<>();
    private Map<Integer, Participant> participantMap = new HashMap<>();

    public void addParticipant(Participant participant) {
        participants.add(participant);
        participantMap.put(participant.getParticipantId(), participant);
        System.out.println("✓ Participant Added: " + participant.getParticipantName());
    }

    public Participant searchParticipant(int participantId) {
        return participantMap.get(participantId);
    }

    public void registerParticipant(int participantId) {
        Participant p = participantMap.get(participantId);
        if (p != null) {
            p.incrementRegistrationCount();
            System.out.println("✓ " + p.getParticipantName() + " registered for event");
        } else {
            System.out.println("✗ Participant not found");
        }
    }

    public ArrayList<Participant> getParticipants() {
        return participants;
    }

    public void displayParticipants() {
        if (participants.isEmpty()) {
            System.out.println("No Participants Available.");
            return;
        }

        System.out.println("\n=== Participant List ===");
        for (Participant p : participants) {
            System.out.println(p);
        }
    }

    public int getTotalParticipants() {
        return participants.size();
    }

    public boolean removeParticipant(int participantId) {
        Participant p = participantMap.remove(participantId);
        if (p != null) {
            participants.remove(p);
            System.out.println("✓ Participant removed successfully");
            return true;
        }
        System.out.println("✗ Participant not found");
        return false;
    }

    public void displayTopParticipants(int count) {
        ArrayList<Participant> sorted = new ArrayList<>(participants);
        sorted.sort((a, b) -> Integer.compare(b.getRegistrationCount(), a.getRegistrationCount()));
        
        System.out.println("\n=== Top " + count + " Most Active Participants ===");
        for (int i = 0; i < Math.min(count, sorted.size()); i++) {
            Participant p = sorted.get(i);
            System.out.println((i + 1) + ". " + p.getParticipantName() + " - " + 
                             p.getRegistrationCount() + " registrations");
        }
    }
}