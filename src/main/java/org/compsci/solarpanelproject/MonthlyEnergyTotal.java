package org.compsci.solarpanelproject;

import java.time.YearMonth;
    /**
     * Stores the total energy production (in kWh) for a specific facility in a given month.
     */
    public class MonthlyEnergyTotal {

        private String date;
        private int siteId;
        private double totalKwh;

        /**
         * Creates a monthly energy total record for one facility.
         *
         * @param date    year and month of the energy total
         * @param siteId   facility identifier
         * @param totalKwh total energy production in kWh
         */
        public MonthlyEnergyTotal(String date, int siteId, double totalKwh) {
            this.date = date;
            this.siteId = siteId;
            this.totalKwh = totalKwh;
        }

        /**
         * Returns the year and month for this total.
         *
         * @return month as {@link YearMonth}
         */
        public String getMonth() {
            return date;
        }

        /**
         * Returns the facility identifier for this total.
         *
         * @return site ID
         */
        public int getSiteId() {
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
