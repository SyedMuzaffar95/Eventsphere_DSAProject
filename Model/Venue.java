package EventSphere.Model;

public class Venue implements Comparable<Venue> {
    private int venueId;
    private String venueName;
    private String location;
    private int capacity;
    private double distance; // Distance for shortest path algorithms
    private int weight; // For MST algorithms

    public Venue(int venueId, String venueName, String location, int capacity) {
        this.venueId = venueId;
        this.venueName = venueName;
        this.location = location;
        this.capacity = capacity;
        this.distance = 0;
        this.weight = 0;
    }

    public Venue(int venueId, String venueName, String location, int capacity, double distance) {
        this(venueId, venueName, location, capacity);
        this.distance = distance;
    }

    public int getVenueId() {
        return venueId;
    }

    public String getVenueName() {
        return venueName;
    }

    public String getLocation() {
        return location;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public int compareTo(Venue other) {
        return Integer.compare(this.venueId, other.venueId);
    }

    @Override
    public String toString() {
        return "Venue ID: " + venueId + " | Name: " + venueName + 
               " | Location: " + location + " | Capacity: " + capacity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Venue venue = (Venue) obj;
        return venueId == venue.venueId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(venueId);
    }
}