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

    /**
     * Sums energy production per facility and month from a list of entries,
     * then sorts the result by month and site ID.
     *
     * @param entries list of parsed {@link SolarData} items
     * @return sorted list of {@link MonthlyEnergyTotal} items
     */
    public ArrayList<MonthlyEnergyTotal> calculateBySiteSortedByMonth(ArrayList<SolarData> entries) {
        ArrayList<MonthlyEnergyTotal> totals = new ArrayList<>();

        // Return an empty list if there are no entries to process
        if (entries == null || entries.isEmpty()) {
            return totals;
        }

        // Go through each entry and add kWh to matching (month, siteId) or create a new total
        for (int i = 0; i < entries.size(); i++) {
            SolarData entry = entries.get(i);
            String month = entry.getDate();
            int siteId = entry.getSiteID();
            double energyKwh = entry.getSiteProduction();

            boolean found = false;

            for (int j = 0; j < totals.size(); j++) {
                MonthlyEnergyTotal item = totals.get(j);
                if (item.getMonth().equals(month) && item.getSiteId() == siteId) {
                    item.addEnergy(energyKwh);
                    found = true;
                    break;
                }
            }

            if (!found) {
                totals.add(new MonthlyEnergyTotal(month, siteId, energyKwh));
            }
        }

        // Sort first by month, then by site ID
        totals.sort(Comparator
                .comparing(MonthlyEnergyTotal::getMonth)
                .thenComparing(MonthlyEnergyTotal::getSiteId));

        return totals;
    }
}

