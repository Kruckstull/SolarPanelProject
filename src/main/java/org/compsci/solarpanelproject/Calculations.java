package org.compsci.solarpanelproject;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;

public class Calculations {


    /**
     * Method that calculates Average Hourly Energi Production on a selected site
     * @param solarDataList: List containing all Solar data from all sites
     * @param selectedSiteID: ID for a given Site
     * @param selectedDate: Date, in string format
     * @return: The average hourly Energy production, in kWh
     */
    public static double calculateAverageHourlyProduction(
            ArrayList<SolarData> solarDataList,
            int selectedSiteID,
            String selectedDate) {

        double total = 0;
        int numberOfHours = 0;

        for (SolarData solarData : solarDataList) {

            if (solarData.getSiteID() == selectedSiteID
                    && solarData.getDate().equals(selectedDate)) {

                total += solarData.getSiteProduction();
                numberOfHours++;
            }
        }

        if(numberOfHours == 0)
            return 0;


        // rounds the total result into a 2 decimal double so it dosent spout a series of the same character infinitely
        return Math.round(((total / numberOfHours) / 1000) * 100.0) / 100.0;
    }


    /**
     * Method that calculates daily total production
     * @param solarDataList: List containing all Solar data from all sites
     * @param selectedSiteID: ID for a given Site
     * @param selectedDate: Date, in string format
     * @return: The daily Total Energy Production, in kWh
     */
    public static double calculateDailyTotal(
            ArrayList<SolarData> solarDataList,
            int selectedSiteID,
            String selectedDate) {

        double total = 0;

        for (SolarData solarData : solarDataList) {

            if (solarData.getSiteID() == selectedSiteID
                    && solarData.getDate().equals(selectedDate)) {

                total += solarData.getSiteProduction();
            }
        }

        return total/1000;
    }

    /**
     * Method that calculates Monthly total production
     * @param solarDataList: List containing all Solar data from all sites
     * @param selectedSiteID: ID for a given Site
     * @param selectedMonth: Date, in string format
     * @return: The daily Total Energy Production, in kWh
     */
    public static double calculateMonthlyEnergyTotal(
            ArrayList<SolarData> solarDataList,
            int selectedSiteID,
            String selectedMonth) {

        double totalProduction = 0;

        for (SolarData solarData : solarDataList) {

            String dataMonth = solarData.getDate().substring(0, 7);

            if (solarData.getSiteID() == selectedSiteID
                    && dataMonth.equals(selectedMonth)) {

                totalProduction += solarData.getSiteProduction();
            }
        }
        return totalProduction/1000;

    }


}

