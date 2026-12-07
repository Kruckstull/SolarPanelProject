
package org.compsci.solarpanelproject;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class solarAppController implements Initializable {

    private ArrayList<SolarData> solarDataList = new ArrayList<>();

    @FXML
    private ComboBox<Integer> facilityPicker;

    @FXML
    private ComboBox<String> datePicker;

    @FXML
    private TextField monthlyFacilityProd;

    @FXML
    private TextField dailyFacilityProd;

    @FXML
    private TextField averageHourlyProduction;

    @FXML
    private BarChart<String, Number> hourlyBarChart;

    @FXML
    private BarChart<String, Number> totalFacilityProd;


    // called when facility is selected
    @FXML
    protected void onFacilitySelected() {
        updateTextFields();
        updateHourlyChart();
        updateMonthlyChart();
    }


    // called when a date is selected
    @FXML
    protected void onDateSelected() {
        updateTextFields();
        updateHourlyChart();
        updateMonthlyChart();
    }


    // Updates all production TextFields
    private void updateTextFields() {

        // Check that both selections have values
        if (facilityPicker.getValue() == null ||
                datePicker.getValue() == null) {
            return;
        }

        int selectedID = facilityPicker.getValue();
        String selectedDay = datePicker.getValue();

        // Extract month from selected date
        String selectedMonth = selectedDay.substring(0, 7);

        System.out.println("Selected Site: " + selectedID);
        System.out.println("Selected Day: " + selectedDay);
        System.out.println("Selected Month: " + selectedMonth);

        // Calculate daily production
        double dailyTotal = Calculations.calculateDailyTotal(
                solarDataList,
                selectedID,
                selectedDay
        );

        // Calculate monthly production
        double monthlyTotal = Calculations.calculateMonthlyEnergyTotal(
                solarDataList,
                selectedID,
                selectedMonth
        );

        // Calculate average hourly production
        double avgHourlyProduction =
                Calculations.calculateAverageHourlyProduction(
                        solarDataList,
                        selectedID,
                        selectedDay
                );

        // Display results in TextFields
        dailyFacilityProd.setText(String.valueOf(dailyTotal));
        monthlyFacilityProd.setText(String.valueOf(monthlyTotal));
        averageHourlyProduction.setText(String.valueOf(avgHourlyProduction));
    }


    // Loads data and populates ComboBoxes
    @Override
    public void initialize(URL location, ResourceBundle resources) {

        try {

            // Read CSV data only once
            solarDataList = SolarDataReader.readData();

            System.out.println("Loaded solar data: " + solarDataList.size());

            // Add unique facility IDs
            for (SolarData row : solarDataList) {

                int facilityID = row.getSiteID();

                if (!facilityPicker.getItems().contains(facilityID)) {
                    facilityPicker.getItems().add(facilityID);
                }
            }

            // Collect unique dates
            ArrayList<String> facilityDate = new ArrayList<>();

            for (SolarData row : solarDataList) {

                String uniqueDate = row.getDate();

                if (!facilityDate.contains(uniqueDate)) {
                    facilityDate.add(uniqueDate);
                }
            }

            // Sort dates chronologically
            facilityDate.sort(String::compareTo);

            // Add dates to ComboBox
            datePicker.getItems().addAll(facilityDate);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        // ComboBox settings
        facilityPicker.setVisibleRowCount(8);
        datePicker.setVisibleRowCount(8);
    }


    // updates the hourly production BarChart
    private void updateHourlyChart() {

        // gives currentfacility and -date selected values from the facility- and datepickers
        Integer currentFacility = facilityPicker.getValue();
        String currentDate = datePicker.getValue();

        // check that both selections have values, if not dont do anything
        if (currentFacility == null || currentDate == null) {
            return;
        }

        int facilityID = currentFacility;

        // creates new chart based on current facility selected
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Site " + facilityID);

        // find production for selected facility and date
        for (SolarData row : solarDataList) {

            if (row.getSiteID() == facilityID && row.getDate().equals(currentDate)) {

                // only calls the hour minutes and seconds from the getTime class
                String hour = row.getTime().substring(0, 5);

                // Wh to kWh
                double kWh = row.getSiteProduction() / 1000;

                // new chart with hourly kwh production
                series.getData().add(
                        new XYChart.Data<>(hour, kWh)
                );
            }
        }

        // remove previous bars if any if passed current facility and current date check
        hourlyBarChart.getData().clear();

        // display new bars
        hourlyBarChart.getData().add(series);
    }

    private void updateMonthlyChart() {
        Integer currentFacility = facilityPicker.getValue();
        String currentDate = datePicker.getValue();

        // dont change the chart if one or both arent selected
        if (currentFacility == null || currentDate == null) {
            return;
        }

        int facilityID = currentFacility;
        String selectedYear = currentDate.substring(0, 4);      // 2016-08-15 -> 2016

        // one total per month: index 0 = january -> index 11 = december
        double[] monthTotals = new double[12];

        for (SolarData row : solarDataList) {
                int month = Integer.parseInt(row.getDate().substring(5, 7));   // 08 -> 8
                monthTotals[month - 1] += row.getSiteProduction() / 1000;      // Wh -> kWh
        }

        String[] monthNames = {"Jan.", "Feb.", "Mar.", "Apr.", "May.", "Jun.",
                "Jul.", "Aug.", "Sep.", "Oct.", "Nov.", "Dec."};

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (int i = 0; i < 12; i++) {
            series.getData().add(new XYChart.Data<>(monthNames[i], monthTotals[i]));
        }
        // remove previous bars
        totalFacilityProd.getData().clear();

        // display new bars
        totalFacilityProd.getData().add(series);
    }

}