package org.compsci.solarpanelproject;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;

public class Calculations {

    public double calculateAverageForSiteOnDay()
    {
        //
        return 0;
    }

    public double calculateAverageForEachSiteInYear()
    {
        return 0;
    }

    public static MonthlyEnergyTotal calculateMonthlyEnergyTotal(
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

        return new MonthlyEnergyTotal(
                selectedMonth, selectedSiteID, totalProduction);
    }


}

