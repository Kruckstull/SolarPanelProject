package org.compsci.solarpanelproject;

import java.time.YearMonth;

/**
 * Stores the total energy production (in kWh) for a specific facility in a given month.
 */
public class MonthlyEnergyTotal {

    private YearMonth month;
    private String siteId;
    private double totalKwh;

    /**
     * Creates a monthly energy total record for one facility.
     *
     * @param month    year and month of the energy total
     * @param siteId   facility identifier
     * @param totalKwh total energy production in kWh
     */
    public MonthlyEnergyTotal(YearMonth month, String siteId, double totalKwh) {
        this.month = month;
        this.siteId = siteId;
        this.totalKwh = totalKwh;
    }

    /**
     * Returns the year and month for this total.
     *
     * @return month as {@link YearMonth}
     */
    public YearMonth getMonth() {
        return month;
    }

    /**
     * Returns the facility identifier for this total.
     *
     * @return site ID
     */
    public String getSiteId() {
        return siteId;
    }

    /**
     * Returns the accumulated energy production in kWh.
     *
     * @return total energy in kWh
     */
    public double getTotalKwh() {
        return totalKwh;
    }

    /**
     * Adds more energy (in kWh) to the existing monthly total.
     *
     * @param energyToAdd energy amount in kWh to add
     */
    public void addEnergy(double energyToAdd) {
        this.totalKwh = this.totalKwh + energyToAdd;
    }
}