package org.compsci.solarpanelproject;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;

public class Calculations {

    public double calculateAverageForSiteOnDay()
    {
        return 0;
    }

    public double calculateAverageForEachSiteInYear()
    {
        return 0;
    }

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

        return (total/numberOfHours)/1000;
    }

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

