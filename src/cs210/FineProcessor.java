/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs210;

import cs210.Fine.FineList;
import cs210.UnprocessedFine.UnProcessedFineList;
import cs210.ProcessedFine.ProcessedFineList;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;



/**
 *
 * @author ASUS
 */
public class FineProcessor {
    public void processAllUnprocessedFines(UnProcessedFineList unprocessedFineList, FineList fineList, ProcessedFineList processedFineList) {

        UnprocessedFine.UnProcessedFineList.Node currentUnprocessedFine = unprocessedFineList.getHead();
        while (currentUnprocessedFine != null) {
            UnprocessedFine unprocessedFine = currentUnprocessedFine.unFine;
            Fine fine = findFineByCode(fineList, unprocessedFine.getViolationCode());
            if (fine == null) {
                System.out.println("No fine found for code: " + unprocessedFine.getViolationCode());
                currentUnprocessedFine = currentUnprocessedFine.next;
                continue;
            }
            String driverID = findDriverIDByPlate(unprocessedFine.getPlateNumber(), processedFineList);

            boolean hasHistory = checkViolationHistory(unprocessedFine.getPlateNumber(), processedFineList);

            ProcessedFine processedFine = processUnprocessedFine(unprocessedFine, fine, hasHistory, driverID);

            processedFineList.addProcessedFine(processedFine);

            currentUnprocessedFine = currentUnprocessedFine.next;
        }
    }

    private Fine findFineByCode(FineList fineList, String violationCode) {
        FineList.Node currentFine = fineList.getHead();
        while (currentFine != null) {
            if (currentFine.nodeFine.getViolationCode().equals(violationCode)) {
                return currentFine.nodeFine;
            }
            currentFine = currentFine.next;
        }
        return null;
    }

    private String findDriverIDByPlate(String plateNumber, ProcessedFineList processedFineList) {
        ProcessedFineList.Node current = processedFineList.getHead();
        while (current != null) {
            if (current.proFine.getPlateNumber().equals(plateNumber)) {
                return current.proFine.getDriverID();
            }
            current = current.next;
        }
        return "Unknown";
    }

    private boolean checkViolationHistory(String plateNumber, ProcessedFineList processedFineList) {
        ProcessedFineList.Node current = processedFineList.getHead();
        while (current != null) {
            if (current.proFine.getPlateNumber().equals(plateNumber)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    private ProcessedFine processUnprocessedFine(UnprocessedFine unprocessedFine, Fine fine, boolean haveHistory, String driverID) {
         double DoublePercentage = fine.getDoublePercantage();
                 int Hour = fine.getHours();
        double finebaseAmount = fine.getFinebaseAmount();
       

        switch (unprocessedFine.getDayType()) {
            case 1:                                                                                                                                     
                Hour *= 2;
                finebaseAmount *= 2;
                break;
            case 2: 
                break;
            case 3: 
                if (!fine.getViolationDegree().equalsIgnoreCase("high")) {
                    Hour = 0;
                }
                break;
            case 4: 
                if (!fine.getViolationDegree().equalsIgnoreCase("high")) 
                { Hour = 0;
                    finebaseAmount = 0;
                }
                break;
        }

        if (haveHistory) {
            finebaseAmount *= 1.10;
            Hour =(int)(Hour*1.10) ;
        }
        finebaseAmount *= 1.15;
      

        return new ProcessedFine(driverID, unprocessedFine.getDate(), true, unprocessedFine.getPlateNumber(),
            fine.getViolationCode(), fine.getDoublePercantage(), finebaseAmount, Hour, true);
    }

    public static void writeFile(File ProcessedFile, ProcessedFineList processedFineList) {
           try {
           PrintWriter pw = new PrintWriter(ProcessedFile);
           ProcessedFineList.Node current = processedFineList.getHead();
           while (current != null) {
               ProcessedFine ProcessedFine = current.proFine;

pw.printf("%s;%s;%s;%s;%s;%.2f;%.2f;%d;%s\n",  ProcessedFine.getDriverID(), ProcessedFine.getDate(), ProcessedFine.isPSUer() ? "yes" : "no", ProcessedFine.getPlateNumber(), ProcessedFine.getViolationCode(), ProcessedFine.getDoublePercentage(), ProcessedFine.getFineAmount(), ProcessedFine.getHours(), ProcessedFine.isCompleted() ? "yes" : "no");
               current = current.next;
           }

           pw.close();
       } catch (FileNotFoundException ex) {
           System.out.println("Error file: " + ex.getMessage());
       }
    }

}
