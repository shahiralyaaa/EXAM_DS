package Exam;
import java.util.LinkedList;
import java.util.Queue;
import java.util.HashMap;
import java.util.Stack;
import java.util.Scanner;

class StatusLog {
    int id;
    String previousStatus;

    public StatusLog(int id, String previousStatus) {
        this.id = id;
        this.previousStatus = previousStatus;
    }
}

public class TrackingSystem {
    Queue<Shipment> shipmentQueue = new LinkedList<>();
    Stack<StatusLog> statusStack = new Stack<>();
    HashMap<Integer, Shipment> shipmentMap = new HashMap<>();

    public void addShipment(int id) {
        Shipment shipment = new Shipment(id);

        shipmentQueue.add(shipment);
        shipmentMap.put(id, shipment);

        System.out.println("Shipment dengan ID " + id + " berhasil ditambahkan");
    }

    public void processShipment() {
        if (shipmentQueue.isEmpty()) {
            System.out.println("Tidak ada shipment yang perlu diproses");
        } else {
            Shipment shipment = shipmentQueue.poll();
            System.out.println("Sedang memproses shipment dengan ID: " + shipment.id);
        }
    }

    public void updateStatus(int id, String status) {
        Shipment shipment = shipmentMap.get(id);

        if (shipment == null) {
            System.out.println("Shipment tidak ditemukan");
        } else {
            statusStack.push(new StatusLog(id, shipment.status));
            shipment.updateStatus(status);
            System.out.println("Status shipment " + id + " telah diubah menjadi " + status);
        }
    }

    public void rollbackStatus() {
        if (statusStack.isEmpty()) {
            System.out.println("Tidak ada status yang bisa di rollback");
        } else {
            StatusLog log = statusStack.pop();
            Shipment shipment = shipmentMap.get(log.id);

            if (shipment != null) {
                shipment.status = log.previousStatus;
                shipment.history.add("ROLLBACK to " + log.previousStatus);

                System.out.println("Status shipment " + log.id + " dikembalikan ke " + log.previousStatus);
            }
        }
    }

    public void searchShipment(int id) {
        Shipment shipment = shipmentMap.get(id);

        if (shipment == null) {
            System.out.println("Shipment tidak ditemukan");
        } else {
            System.out.println("Shipment ID: " + shipment.id);
            System.out.println("Status: " + shipment.status);
            shipment.showHistory();
        }
    }

    public static void main(String[] args) {
        TrackingSystem system = new TrackingSystem();
        Scanner input = new Scanner(System.in);

        int pilih = 0;

        while (pilih != 6) {
            System.out.println("\nMenu Pelacakan Pengiriman Paket");
            System.out.println("1. Tambah Shipment");
            System.out.println("2. Proses Shipment");
            System.out.println("3. Update Status");
            System.out.println("4. Rollback Status");
            System.out.println("5. Cari Shipment");
            System.out.println("6. Keluar");

            System.out.print("Pilih Menu: ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1: {
                    System.out.print("Masukkan ID shipment: ");
                    int id = input.nextInt();

                    system.addShipment(id);
                    break;
                }

                case 2: {
                    system.processShipment();
                    break;
                }

                case 3: {
                    System.out.print("Masukkan ID shipment: ");
                    int idUpdate = input.nextInt();
                    input.nextLine();

                    System.out.print("Masukkan status baru: ");
                    String status = input.nextLine();

                    system.updateStatus(idUpdate, status);
                    break;
                }

                case 4: {
                    system.rollbackStatus();
                    break;
                }

                case 5: {
                    System.out.print("Masukkan ID shipment: ");
                    int idCari = input.nextInt();

                    system.searchShipment(idCari);
                    break;
                }

                case 6: {
                    System.out.println("Keluar dari menu");
                    break;
                }

                default: {
                    System.out.println("Menu tidak tersedia");
                }
            }
        }

        input.close();
    }
}
