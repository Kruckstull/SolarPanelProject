package org.compsci.solarpanelproject;


/**
 * Represents an individual solar production measurement.
 */
public class SolarData {

    private String date;
    private String time;
    private int siteID;
    private double siteProduction;



    /**
     * Initializes a solar production measurement.
     *
     * @param date: the date of the measurement
     * @param time: the time of the measurement
     * @param siteID: the facility identifier
     * @param siteProduction: recorded production in Wh
     */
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
