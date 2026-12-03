package org.compsci.solarpanelproject;

public class SolarData {

    private String date;
    private String time;
    private int siteID;
    private double siteProduction;

    public SolarData(String date, String time, int siteID, double siteProduction) {
        this.date = date;
        this.time = time;
        this.siteID = siteID;
        this.siteProduction = siteProduction;

    }
    public String getDate() {
        return date;

    }
    public String getTime() {
        return time;
    }
    public int getSiteID() {
        return siteID;
    }
    public double getSiteProduction() {
        return siteProduction;
    }

}
