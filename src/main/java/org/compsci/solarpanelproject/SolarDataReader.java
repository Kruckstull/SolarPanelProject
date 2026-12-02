package org.compsci.solarpanelproject;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Reads solar production readings from a tab-separated file and returns
 * parsed entries with month, site ID, and energy in kWh.
 */
public class SolarDataReader {

    /**
     * Represents one parsed reading needed for monthly totals per site.
     */
    public static class SolarEntry {
        private final YearMonth month;
        private final String siteId;
        private final double energyKwh;

        /**
         * Creates a solar entry.
         *
         * @param month     year and month extracted from the reading timestamp
         * @param siteId    unique identifier of the solar site (sid)
         * @param energyKwh recorded energy production in kWh (online)
         */
        public SolarEntry(YearMonth month, String siteId, double energyKwh) {
            this.month = month;
            this.siteId = siteId;
            this.energyKwh = energyKwh;
        }

        public YearMonth getMonth() {
            return month;
        }

        public String getSiteId() {
            return siteId;
        }

        public double getEnergyKwh() {
            return energyKwh;
        }
    }

    /**
     * Reads all valid entries from the given tab-separated file.
     *
     * @param inputFile downloaded file containing solar production data
     * @return list of parsed {@link SolarEntry} objects
     * @throws FileNotFoundException if the file cannot be found
     */
    public List<SolarEntry> readEntries(File inputFile) throws FileNotFoundException {
        // Store all valid parsed entries in a list
        List<SolarEntry> entries = new ArrayList<>();

        Scanner scanner = new Scanner(inputFile);

        // Skip header row if the first line starts with column names like "time"
        if (scanner.hasNextLine()) {
            String firstLine = scanner.nextLine().trim();
            if (!firstLine.isEmpty() && !firstLine.toLowerCase().startsWith("time")) {
                SolarEntry entry = parseLine(firstLine);
                if (entry != null) {
                    entries.add(entry);
                }
            }
        }

        // Read remaining lines from the file
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                SolarEntry entry = parseLine(line);
                if (entry != null) {
                    entries.add(entry);
                }
            }
        }

        scanner.close();
        return entries;
    }

    /**
     * Parses a single tab-separated line into a {@link SolarEntry}.
     */
    private SolarEntry parseLine(String line) {
        String[] parts = line.split("\t");
        if (parts.length < 3) {
            return null;
        }

        // Separate date part from timestamp (e.g. "2026-06-15 12:00:00" or "2026-06-15T12:00:00")
        String datePart = parts[0].trim().split("[T ]")[0];
        YearMonth month = YearMonth.from(LocalDate.parse(datePart));
        String siteId = parts[1].trim();
        double energyKwh = Double.parseDouble(parts[2].trim().replace(",", "."));

        return new SolarEntry(month, siteId, energyKwh);
    }
}

