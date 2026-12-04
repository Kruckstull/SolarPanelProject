package org.compsci.solarpanelproject;

public class MonthlyEnergyTotal {

    private String date;
    private int siteId;
    private double totalKwh;

    public MonthlyEnergyTotal(String date, int siteId, double totalKwh) {
        this.date = date;
        this.siteId = siteId;
        this.totalKwh = totalKwh;
    }

    public String getMonth() {
        return date;
    }

    public int getSiteId() {
        return siteId;
    }

    public double getTotalKwh() {
        return totalKwh;
    }

    public void addEnergy(double energyToAdd) {
        totalKwh += energyToAdd;
    }
}