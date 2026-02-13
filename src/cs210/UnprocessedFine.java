/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs210;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class UnprocessedFine  {
  private String plateNumber;
    private String date;
    private String violationCode;
    private String location;
    private int dayType;

   
    public UnprocessedFine(String plateNumber, String date, String violationCode, String location, int dayType) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.violationCode = violationCode;
        this.location = location;
        this.dayType = dayType;
    }
 public static class UnProcessedFineList {
        public class Node {
            UnprocessedFine unFine;
            Node next;

            Node(UnprocessedFine fine) {
                this.unFine = fine;
                this.next = null;
            }
        }

        private Node head;
        private Node tail;
        private int size;
        
        public UnProcessedFineList() {
            this.head = null;
            this.tail = null;
            this.size = 0;
        }

        public void addUnProcessedFine(UnprocessedFine fine) {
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
  
       public void readFile(File infile) throws FileNotFoundException {
            try {
                Scanner input = new Scanner(infile);
                while (input.hasNextLine()) {
                    String[] line = input.nextLine().split(";");
   UnprocessedFine fine = new UnprocessedFine(  line[0].trim(), line[1].trim(),  line[2].trim(), line[3].trim(),  Integer.parseInt(line[4]));
                addUnProcessedFine(fine);
                }
                input.close();
            } catch (FileNotFoundException e) {
                System.out.println("File not found: " + e.getMessage());
            }
        }

        public void printUnprocessedFines() {
        Node currentFine = head;
        while (currentFine != null) {
            UnprocessedFine fine = currentFine.unFine;
            System.out.println(fine.getPlateNumber() + "; " + fine.getDate() + "; " + fine.getViolationCode() + "; " +fine.getLocation() + "; " + fine.getDayType());
            currentFine = currentFine.next;
        }
    }

        public Node getHead() {
            return head;
        }

        public Node getTail() {
            return tail;
        }
        

}
    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getViolationCode() {
        return violationCode;
    }

    public void setViolationCode(String violationCode) {
        this.violationCode = violationCode;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
        }

    public int getDayType() {
        return dayType;
    }

    public void setDayType(int dayType) {
        this.dayType = dayType;
    }

    @Override
    public String toString() {
        return plateNumber + ";" + date + ";" + violationCode + ";" + location + ";" + dayType;
    }}