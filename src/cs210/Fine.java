/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs210;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

/**
 *
 * @author ASUS
 */
public class Fine {

    private String ViolationCode;
    private String ViolationDescription;
    private String ViolationDegree;
    private double FinebaseAmount;
    private double DoublePercantage;
    private int Hours;
    private boolean both;

    public Fine(String ViolationCode, String ViolationDescription, String ViolationDegree, double FinebaseAmount, double Double, int Hours, Boolean both) {
        this.ViolationCode = ViolationCode;
        this.ViolationDescription = ViolationDescription;
        this.ViolationDegree = ViolationDegree;
        this.FinebaseAmount = FinebaseAmount;
        this.DoublePercantage = Double;
        this.Hours = Hours;
        this.both = both;
    }

    public static class FineList {

        public static class Node {

            Fine nodeFine;
            Node next;

            Node(Fine fine) {
                this.nodeFine = fine;
                this.next = null;
            }
        }
        private Node head;
        private int size;
        private Node tail;

        public FineList() {
            this.head = null;
            this.tail = null;
            this.size = 0;
        }

        public void addFine(Fine fine) {
            Node newNode = new Node(fine);
            if (head == null) {
                head = newNode;
                tail = newNode;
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

        public void readFile(File infile) {

            try {
                Scanner input = new Scanner(infile);
                while (input.hasNext()) {
                    String[] line = input.nextLine().split(";");
                    Fine fine = new Fine(line[0].trim(), line[1].trim(), line[2].trim(), Double.parseDouble(line[3]), Double.parseDouble(line[4]), Integer.parseInt(line[5]), line[6].equalsIgnoreCase("yes"));
                    addFine(fine);
                }
                input.close();
            } catch (FileNotFoundException ex) {
                System.out.println("File not found: " + ex.getMessage());
            }
        }

        public void printFineList() {
            Node currentFine = head;
            while (currentFine != null) {
                Fine fine = currentFine.nodeFine;
                System.out.println(fine.getViolationCode() + "; " + fine.getViolationDescription() + "; " + fine.getViolationDegree() + "; " + fine.getFinebaseAmount() + "; " + fine.getDoublePercantage() + "; " + fine.getHours() + "; " + (fine.isBoth() ? "yes" : "no"));
                currentFine = currentFine.next;
            }
        }
    }

    public String getViolationCode() {
        return ViolationCode;
    }

    public String getViolationDescription() {
        return ViolationDescription;
    }

    public String getViolationDegree() {
        return ViolationDegree;
    }

    public double getFinebaseAmount() {
        return FinebaseAmount;
    }

    public double getDoublePercantage() {
        return DoublePercantage;
    }

    public int getHours() {
        return Hours;
    }

    public boolean isBoth() {
        return both;
    }

}
