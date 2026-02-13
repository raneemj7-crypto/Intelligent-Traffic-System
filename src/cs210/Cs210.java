/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cs210;

import cs210.Fine.FineList;
import java.io.*;
import java.time.*;

/**
 *
 * @author ASUS
 */
public class Cs210 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        try{
             Clock clock = Clock.systemDefaultZone();
            Instant startTime = clock.instant();
            File finesFile = new File("FineBase.txt");
            FineList fineList = new Fine.FineList();
            fineList.readFile(finesFile);

            File processedFinesFile = new File("Processed.txt");
            ProcessedFine.ProcessedFineList processedFineList = new ProcessedFine.ProcessedFineList();
            processedFineList.readFile(processedFinesFile);

            File unprocessedFinesFile = new File("Unprocessed.txt");
            UnprocessedFine.UnProcessedFineList unprocessedFineList = new UnprocessedFine.UnProcessedFineList();
            unprocessedFineList.readFile(unprocessedFinesFile);

            Instant endTime = clock.instant();
            Duration readDuration = Duration.between(startTime, endTime);
            System.out.println("Time Read Files: " + readDuration.toMillis() + " ms");

            Instant startProcessTime = clock.instant();
            FineProcessor processor = new FineProcessor();
            processor.processAllUnprocessedFines(unprocessedFineList, fineList, processedFineList);

            Instant endProcessTime = clock.instant();
            Duration processDuration = Duration.between(startProcessTime, endProcessTime);
            System.out.println("Time process fines: " + processDuration.toMillis() + " ms");

            Instant startWriteTime = clock.instant();
            FineProcessor.writeFile(processedFinesFile, processedFineList);
            Instant endWrite = clock.instant(); // End writing time
            Duration writeDuration = Duration.between(startWriteTime, endWrite);
            System.out.println("Time write processed fines: " + writeDuration.toMillis() + " ms");

            System.out.println("Processing completed");

    } catch (FileNotFoundException e) {
        System.out.println("Error: " + e.getMessage());
    }
    }
    
}
