import org.compsci.solarpanelproject.SolarData;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class SolarDataReader
{
    public static void main(String[] args) throws FileNotFoundException {

        File file = new File("src/file/solcelledata.csv");
        Scanner scanner = new Scanner(file);
        scanner.nextLine();

        ArrayList<SolarData> solarDataList = new ArrayList<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] values = line.split(",");


            if(values.length < 5) {
                continue;
            }

            String[] dateTime = values[1].split("T");

            String date = dateTime[0];
            String time = dateTime[1];

            int siteID = Integer.parseInt(values[2]);
            double siteProduction = Double.parseDouble(values[4]);

            SolarData solarData = new SolarData(date, time, siteID, siteProduction);
            solarDataList.add(solarData);

        }

        System.out.println(solarDataList.size());

        scanner.close();




    }


}
