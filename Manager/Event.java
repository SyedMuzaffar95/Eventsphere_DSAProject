package EventSphere.Manager;

public class Event implements Comparable<Event> {
    private int eventId;
    private String eventName;
    private String venue;
    private String date;
    private int ticketPrice;
    private int registrations;
    private int popularity; // For sorting by popularity
    private long startTime; // For activity selection
    private long endTime;   // For activity selection

    public Event(int eventId, String eventName, String venue, String date, int ticketPrice) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.venue = venue;
        this.date = date;
        this.ticketPrice = ticketPrice;
        this.registrations = 0;
        this.popularity = 0;
        this.startTime = 0;
        this.endTime = 0;
    }

    public Event(int eventId, String eventName, String venue, String date, int ticketPrice, 
                 long startTime, long endTime) {
        this(eventId, eventName, venue, date, ticketPrice);
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public String getVenue() {
        return venue;
    }

    public String getDate() {
        return date;
    }

    public int getTicketPrice() {
        return ticketPrice;
    }

    public int getRegistrations() {
        return registrations;
    }

    public int getPopularity() {
        return popularity;
    }

    public void setPopularity(int popularity) {
        this.popularity = popularity;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void registerParticipant() {
        registrations++;
        popularity++;
    }

    @Override
    public int compareTo(Event other) {
        return Integer.compare(this.eventId, other.eventId);
    }

    @Override
    public String toString() {
        return "Event ID : " + eventId +
                "\nEvent Name : " + eventName +
                "\nVenue : " + venue +
                "\nDate : " + date +
                "\nTicket Price : " + ticketPrice +
                "\nRegistrations : " + registrations +
                "\nPopularity : " + popularity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Event event = (Event) obj;
        return eventId == event.eventId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(eventId);
    }
}