package org.compsci.solarpanelproject;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * Handles the import of solar production data from the CSV file
 */

public class SolarDataReader
{
    /**
     * Reads the CSV file, converts each valid row into a SolarData object
     * and stores the object in an ArrayList.
     *
     * @param args: command-line arguments
     * @throws FileNotFoundException: if the CSV file cannot be found, the program stops
     */
    public static void main(String[] args) throws FileNotFoundException {

        File file = new File("src/file/solcelledata.csv");
        Scanner scanner = new Scanner(file);
        // Skips the CSV header
        scanner.nextLine();

        ArrayList<SolarData> solarDataList = new ArrayList<>();


        // Read and process each row in the CSV file
        while (scanner.hasNextLine()) {

            // Extract the values from the current row by splitting the line at each comma
            String line = scanner.nextLine();
            String[] values = line.split(",");


            // Separate date and time from the timestamp
            String[] dateTime = values[1].split("T");

            String date = dateTime[0];
            String time = dateTime[1];


            // Extract site ID and the production value in Wh
            int siteID = Integer.parseInt(values[2]);
            double siteProduction = Double.parseDouble(values[4]);

            // Create a SolarData object and add it to the ArrayList
            SolarData solarData = new SolarData(date, time, siteID, siteProduction);
            solarDataList.add(solarData);

        }

        // Test af læsning a filen TODO: FJERNES!!
        System.out.println(solarDataList.size());

        scanner.close();




    }


}
