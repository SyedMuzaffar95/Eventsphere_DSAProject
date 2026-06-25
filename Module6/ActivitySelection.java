package EventSphere.Module6;

import EventSphere.Manager.Event;
import java.util.*;

/**
 * Activity Selection Problem - Greedy Algorithm
 * Schedule non-overlapping events to maximize number of events
 * Classic greedy algorithm for optimization
 */
public class ActivitySelection {

    public static class Activity {
        String name;
        int startTime, endTime;

        public Activity(String name, int startTime, int endTime) {
            this.name = name;
            this.startTime = startTime;
            this.endTime = endTime;
        }

        @Override
        public String toString() {
            return name + " [" + startTime + "-" + endTime + "]";
        }
    }

    public static List<Activity> selectActivities(List<Activity> activities) {
        System.out.println("\n=== Activity Selection Problem ===");

        // Sort by end time
        activities.sort((a, b) -> Integer.compare(a.endTime, b.endTime));

        List<Activity> selected = new ArrayList<>();
        selected.add(activities.get(0));

        int lastEndTime = activities.get(0).endTime;

        for (int i = 1; i < activities.size(); i++) {
            if (activities.get(i).startTime >= lastEndTime) {
                selected.add(activities.get(i));
                lastEndTime = activities.get(i).endTime;
            }
        }

        return selected;
    }

    public static void displaySelected(List<Activity> selected) {
        System.out.println("\n✓ Selected Activities (Non-overlapping):");
        int count = 1;
        for (Activity activity : selected) {
            System.out.println(count + ". " + activity);
            count++;
        }
        System.out.println("Total Activities Scheduled: " + selected.size());
    }
}
