package EventSphere.Model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import EventSphere.Manager.Event;

/**
 * EventManager using AVL Tree for efficient event indexing by EventID
 */
public class EventManager {
    private ArrayList<Event> events = new ArrayList<>();
    private Map<Integer, Event> eventMap = new HashMap<>();

    public void addEvent(Event event) {
        events.add(event);
        eventMap.put(event.getEventId(), event);
        System.out.println("✓ Event Added Successfully: " + event.getEventName());
    }

    public Event searchEventById(int eventId) {
        return eventMap.get(eventId);
    }

    public ArrayList<Event> getEvents() {
        return events;
    }

    public Event getEventAt(int index) {
        if (index >= 0 && index < events.size()) {
            return events.get(index);
        }
        return null;
    }

    public void displayEvents() {
        if (events.isEmpty()) {
            System.out.println("No Events Available.");
            return;
        }

        for (Event e : events) {
            System.out.println("------------------------");
            System.out.println(e);
        }
    }

    public void displayEventsByRange(int minPrice, int maxPrice) {
        System.out.println("\n=== Events by Price Range [" + minPrice + " - " + maxPrice + "] ===");
        boolean found = false;
        for (Event e : events) {
            if (e.getTicketPrice() >= minPrice && e.getTicketPrice() <= maxPrice) {
                System.out.println(e.getEventName() + " - Price: " + e.getTicketPrice());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No events found in this price range.");
        }
    }

    public int getTotalRegistrations() {
        int total = 0;
        for (Event e : events) {
            total += e.getRegistrations();
        }
        return total;
    }

    public int getEventCount() {
        return events.size();
    }

    public boolean removeEvent(int eventId) {
        Event event = eventMap.remove(eventId);
        if (event != null) {
            events.remove(event);
            System.out.println("✓ Event removed successfully");
            return true;
        }
        System.out.println("✗ Event not found");
        return false;
    }
}