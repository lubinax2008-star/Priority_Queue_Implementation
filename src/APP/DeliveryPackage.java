package APP;

public class DeliveryPackage implements Comparable<DeliveryPackage> {

    public int id;
    public String description;
    public int priority;

    public DeliveryPackage(int id, String description, int priority) {
        this.id = id;
        this.description = description;
        this.priority = priority;
    }

    @Override
    public int compareTo(DeliveryPackage other) {
        return Integer.compare(this.priority, other.priority);
    }  // lower number = higher priority

    @Override
    public String toString() {
        return "[ID: " + id +
               ", Desc: " + description +
               ", Priority: " + priority + "]";
    }
}
