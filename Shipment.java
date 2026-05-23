package Exam;
import java.util.ArrayList;

public class Shipment {
    int id;
    String status;
    ArrayList<String> history;

    public Shipment (int id) {
        this.id = id;
        this.status = "CREATED";
        this.history = new ArrayList<>();
        this.history.add(this.status);
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
        this.history.add(this.status);
    }

    public void showHistory() {
        System.out.println("History status shipment" + id + ":");
        for (String h : history) {
            System.out.println("- " + h);
        }
    }
}

