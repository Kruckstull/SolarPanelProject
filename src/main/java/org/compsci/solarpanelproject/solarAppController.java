package org.compsci.solarpanelproject;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.FileNotFoundException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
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
    protected void onFacilitySelected() {

        // Tjek at begge ComboBoxes har en værdi
        if (facilityPicker.getValue() == null || datePicker.getValue() == null) {
            return;
        }

        int selectedID = facilityPicker.getValue();
        String selectedDay = datePicker.getValue();

        // Udleder måneden fra datoen, f.eks. 2016-08-15 -> 2016-08
        String selectedMonth = selectedDay.substring(0, 7);

        System.out.println("Selected Site: " + selectedID);
        System.out.println("Selected Day: " + selectedDay);
        System.out.println("Selected Month: " + selectedMonth);

        // Beregn dagens produktion
        double dailyTotal = Calculations.calculateDailyTotal(
                solarDataList,
                selectedID,
                selectedDay
        );

        // Beregn månedens produktion
        double monthlyTotal = Calculations.calculateMonthlyEnergyTotal(
                solarDataList,
                selectedID,
                selectedMonth
        );

        // Beregn gennemsnitlige time produktion
        double avgHourlyProduction = Calculations.calculateAverageHourlyProduction(
                solarDataList,
                selectedID,
                selectedDay
                );

        // Vis resultaterne i TextFields
        dailyFacilityProd.setText(String.valueOf(dailyTotal));
        monthlyFacilityProd.setText(String.valueOf(monthlyTotal));
        averageHourlyProduction.setText(String.valueOf(avgHourlyProduction));
    }

    @FXML
    protected void onDateSelected(){
        onFacilitySelected();

    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {

        // makes an enhanced for loop that checks the array list of sid and adds them to items
        try {
            ArrayList<SolarData> facilityData = SolarDataReader.readData();
            for (SolarData row : facilityData) {
                int facilityID = row.getSiteID();
                if (!facilityPicker.getItems().contains(facilityID)) {
                    facilityPicker.getItems().add(facilityID);
                }
            }
            ArrayList<String> facilityDate = new ArrayList<>();    // unique dates, kept in order
            String lastDate = "";                           // date of the previous row

            for (SolarData row : facilityData) {
                String uniqueDates = row.getDate();
                if (!uniqueDates.equals(lastDate)) {
                    if (!facilityDate.contains(uniqueDates)) {
                        int i = 0;
                        while (i < facilityDate.size() && facilityDate.get(i).compareTo(uniqueDates) < 0) {
                            i++;
                        }
                        facilityDate.add(i, uniqueDates);
                    }
                    lastDate = uniqueDates;
                }
            }

            ArrayList<String> facilityMonths = new ArrayList<>();

            for (SolarData row : facilityData)
            {
                String month = row.getDate().substring(0,7);

                if(!facilityMonths.contains(month))
                {
                    facilityMonths.add(month);
                }
            }

            datePicker.getItems().addAll(facilityDate);

        } catch (FileNotFoundException e) {

            //facilityPicker.getItems().addAll(298, 2506, 15523, 16008, 16009, 16010, 16011, 16012, 16013, 16014, 16015, 16016, 16017, 16018, 16019, 16020, 16021, 16022, 16023, 16024, 16025, 22224, 22229, 41460, 54280, 54282, 54284, 54286, 54288, 54290, 54292, 54374, 54376, 54378, 54384, 54386, 54388, 54390, 54392, 54394, 54396, 54399, 54401, 54403, 54405, 54407, 54409, 54411, 54416, 54449, 57115, 57116, 57117, 57118, 57119, 57120, 57122, 57123, 57124, 57126, 60127, 60129, 60131, 82445, 84671, 84673, 87887, 87891, 88062);
            facilityPicker.setVisibleRowCount(8);
            facilityPicker.getStylesheets().add(getClass().getResource("/usablesProperties.css").toExternalForm());
            facilityPicker.getSelectionModel();

            datePicker.setVisibleRowCount(8);
            datePicker.getStylesheets().add(getClass().getResource("/usablesProperties.css").toExternalForm());
            datePicker.getSelectionModel();
        }
        try {
            solarDataList = SolarDataReader.readData();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        // make an enhanced for loop that checks the array list of sid and adds them to items
//        facilityPicker.getItems().addAll(298, 2506, 15523, 16008, 16009, 16010, 16011, 16012, 16013, 16014, 16015, 16016, 16017, 16018, 16019, 16020, 16021, 16022, 16023, 16024, 16025, 22224, 22229, 41460, 54280, 54282, 54284, 54286, 54288, 54290, 54292, 54374, 54376, 54378, 54384, 54386, 54388, 54390, 54392, 54394, 54396, 54399, 54401, 54403, 54405, 54407, 54409, 54411, 54416, 54449, 57115, 57116, 57117, 57118, 57119, 57120, 57122, 57123, 57124, 57126, 60127, 60129, 60131, 82445, 84671, 84673, 87887, 87891, 88062);
//        System.out.println("items: " + facilityPicker.getItems().size());
//        facilityPicker.setVisibleRowCount(8);
//        facilityPicker.getStylesheets().add(getClass().getResource("/usablesProperties.css").toExternalForm());
//        facilityPicker.getSelectionModel();
    }



}
