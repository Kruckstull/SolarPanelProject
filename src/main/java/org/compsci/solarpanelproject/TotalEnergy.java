package org.compsci.solarpanelproject;

import org.compsci.solarpanelproject.SolarDataReader.SolarEntry;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Calculates total energy production (in kWh) for each facility,
 * sorted chronologically by month and then by facility ID.
 */
public class TotalEnergy {

    /**
     * Sums energy production per facility and month from a list of entries,
     * then sorts the result by month and site ID.
     *
     * @param entries list of parsed {@link SolarEntry} items
     * @return sorted list of {@link MonthlyEnergyTotal} items
     */
    public ArrayList<MonthlyEnergyTotal> calculateBySiteSortedByMonth(ArrayList<SolarEntry> entries) {
        ArrayList<MonthlyEnergyTotal> totals = new ArrayList<>();

        // Return an empty list if there are no entries to process
        if (entries == null || entries.isEmpty()) {
            return totals;
        }

        // Go through each entry and add kWh to matching (month, siteId) or create a new total
        for (int i = 0; i < entries.size(); i++) {
            SolarEntry entry = entries.get(i);
            YearMonth month = entry.getMonth();
            String siteId = entry.getSiteId();
            double energyKwh = entry.getEnergyKwh();

            boolean found = false;

            for (int j = 0; j < totals.size(); j++) {
                MonthlyEnergyTotal item = totals.get(j);
                if (item.getMonth().equals(month) && item.getSiteId().equals(siteId)) {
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