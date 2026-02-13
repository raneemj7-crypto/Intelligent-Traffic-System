/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs210;

/**
 *
 * @author ASUS
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ProcessedFine {

    private String driverID;
    private String date;
    private boolean PSUer;
    private String plateNumber;
    private String violationCode;
    private double doublePercentage;
    private double fineAmount;
    private int hours;
    private boolean completed;

    public ProcessedFine(String driverID, String date, boolean PSUer, String plateNumber, String violationCode, double doublePercentage, double fineAmount, int hours, boolean completed) {
        this.driverID = driverID;
        this.date = date;
        this.PSUer = PSUer;
        this.plateNumber = plateNumber;
        this.violationCode = violationCode;
        this.doublePercentage = doublePercentage;
        this.fineAmount = fineAmount;
        this.hours = hours;
        this.completed = completed;
    }

    public static class ProcessedFineList {

        public class Node {

            ProcessedFine proFine;
            Node next;

            Node(ProcessedFine fine) {
                this.proFine = fine;
                this.next = null;
            }
        }

        private Node head;
        private Node tail;
        private int size;

        public ProcessedFineList() {
            this.head = null;
            this.tail = null;
            this.size = 0;
        }

        public void addProcessedFine(ProcessedFine fine) {
            Node newNode = new Node(fine);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
            size++;
        }

        public int getSize() {
            return size;
        }

        public Node getHead() {
            return head;
        }

        public Node getTail() {
            return tail;
        }

        public void readFile(File file) {
            try {
                Scanner input = new Scanner(file);
                while (input.hasNextLine()) {
                    String[] line = input.nextLine().split(";");
                    ProcessedFine fine = new ProcessedFine(line[0].trim(), line[1].trim(), line[2].trim().equalsIgnoreCase("yes"), line[3].trim(), line[4].trim(), Double.parseDouble(line[5]), Double.parseDouble(line[6]), Integer.parseInt(line[7]), line[8].trim().equalsIgnoreCase("yes"));
                    addProcessedFine(fine);
                }
                input.close();
            } catch (FileNotFoundException e) {
                System.out.println("File not found: " + e.getMessage());
            }
        }

        public void printProcessedFines() {
            Node current = head;
            while (current != null) {
                ProcessedFine fine = current.proFine;
                System.out.println(fine.driverID + "; " + fine.date + "; " + fine.PSUer + "; " + fine.plateNumber + "; "
                        + fine.violationCode + "; " + fine.fineAmount + "; " + fine.hours + "; " + fine.completed);
                current = current.next;
            }
        }
    }

    public String getDriverID() {
        return driverID;
    }

    public String getDate() {
        return date;
    }

    public boolean isPSUer() {
        return PSUer;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getViolationCode() {
        return violationCode;
    }

    public double getDoublePercentage() {
        return doublePercentage;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public int getHours() {
        return hours;
    }

    public boolean isCompleted() {
        return completed;
    }

}
