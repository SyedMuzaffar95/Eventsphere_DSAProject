package EventSphere.Manager;

public class Participant implements Comparable<Participant> {
    private int participantId;
    private String participantName;
    private String email;
    private int registrationCount; // For frequency analysis
    private int ticketsPurchased;  // For knapsack problems

    public Participant(int participantId, String participantName, String email) {
        this.participantId = participantId;
        this.participantName = participantName;
        this.email = email;
        this.registrationCount = 0;
        this.ticketsPurchased = 0;
    }

    public int getParticipantId() {
        return participantId;
    }

    public String getParticipantName() {
        return participantName;
    }

    public String getEmail() {
        return email;
    }

    public int getRegistrationCount() {
        return registrationCount;
    }

    public void incrementRegistrationCount() {
        this.registrationCount++;
    }

    public int getTicketsPurchased() {
        return ticketsPurchased;
    }

    public void setTicketsPurchased(int tickets) {
        this.ticketsPurchased = tickets;
    }

    @Override
    public int compareTo(Participant other) {
        return Integer.compare(this.participantId, other.participantId);
    }

    @Override
    public String toString() {
        return participantId + " | " + participantName + " | " + email + 
               " | Registrations: " + registrationCount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Participant participant = (Participant) obj;
        return participantId == participant.participantId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(participantId);
    }
}