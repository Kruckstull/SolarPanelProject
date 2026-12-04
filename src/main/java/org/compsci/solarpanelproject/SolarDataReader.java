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
     * @throws FileNotFoundException: if the CSV file cannot be found, the program stops
     */
    public static ArrayList<SolarData> readData()  throws FileNotFoundException {

        File file = new File("src/File/solcelledata.csv");
        Scanner scanner = new Scanner(file);
        // Skips the CSV header
        scanner.nextLine();

        ArrayList<SolarData> solarDataList = new ArrayList<>();

        // Read and process each row in the CSV file
        while (scanner.hasNextLine()) {

            // Extract the values from the current row by splitting the line at each comma
            String line = scanner.nextLine();
            SolarData solarData = getSolarData(line);
            solarDataList.add(solarData);

        }

        System.out.println(solarDataList.size());

        scanner.close();

        return solarDataList;
    }

    private static SolarData getSolarData(String line) {
        String[] values = line.split(",");

        // Separate date and time from the timestamp
        String[] dateTime = values[1].split("T");

        // Extract site ID and the production value in Wh
        String date = dateTime[0];
        String time = dateTime[1];

        // Create a SolarData object and add it to the ArrayList
        int siteID = Integer.parseInt(values[2]);
        double siteProduction = Double.parseDouble(values[4]);

        SolarData solarData = new SolarData(date, time, siteID, siteProduction);
        return solarData;
    }


}
