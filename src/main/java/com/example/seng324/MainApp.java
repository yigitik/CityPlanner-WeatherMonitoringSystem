package com.example.seng324;

import com.example.decorator.*;
import com.example.iterator.FilteredWeatherIterator;
import com.example.model.City;
import com.example.model.WeatherState;
import com.example.observer.WeatherProvider;
import com.example.repository.CityRepository;
import com.example.strategy.*;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.*;
import java.util.stream.Collectors;

/**
 * JavaFX entry point – updated according to new requirements.
 * - Replaces Population per City bar chart with a static City Temperatures table
 * - Adds an 'All Cities' list next to the filtered list
 * - Sorting applies only to the All Cities list
 * - Temperature values are shown in red
 */
public class MainApp extends Application {

    /* --- data models --- */
    private final ObservableList<City> cityData = FXCollections.observableArrayList();
    private final ObservableList<City> allCitiesData = FXCollections.observableArrayList();

    private final Map<String, CitySorter> sorters = Map.of(
            "Name", new NameSorter(),
            "Population", new PopulationSorter(),
            "Area", new AreaSorter()
    );

    /* --- UI controls --- */
    private PieChart pieChart;
    private BarChart<String, Number> temperatureBarChart;

    @Override
    public void start(Stage primaryStage) {

        /* ---------- left side – two city lists + controls ---------- */
        cityData.addAll(CityRepository.getInstance().getCities());        // filtered list – starts full
        allCitiesData.addAll(CityRepository.getInstance().getCities());   // unfiltered list

        ListView<City> filteredListView = new ListView<>(cityData);
        filteredListView.setPrefWidth(220);

        ListView<City> allCitiesListView = new ListView<>(allCitiesData);
        allCitiesListView.setPrefWidth(220);
        allCitiesListView.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(City city, boolean empty) {
                super.updateItem(city, empty);
                if (empty || city == null) setText(null);
                else setText(String.format("%s (%,d – %.1f km²)",
                        city.getName(), city.getPopulation(), city.getArea()));
            }
        });

        HBox listsBox = new HBox(6, filteredListView, allCitiesListView);

        ComboBox<String> sortBox = new ComboBox<>(FXCollections.observableArrayList(sorters.keySet()));
        sortBox.getSelectionModel().selectFirst();
        sortBox.setOnAction(e -> {
            CitySorter sorter = sorters.get(sortBox.getValue());
            sorter.sort(allCitiesData);
        });
        sorters.get(sortBox.getValue()).sort(allCitiesData);

        ComboBox<WeatherState> weatherFilter = new ComboBox<>(FXCollections.observableArrayList(WeatherState.values()));
        weatherFilter.setPromptText("Filter Weather");
        weatherFilter.setOnAction(e -> applyFilter(weatherFilter.getValue()));

        VBox left = new VBox(8, listsBox, sortBox, weatherFilter);
        left.setPadding(new Insets(10));

        /* ---------- centre – bar chart + pie chart ---------- */
        temperatureBarChart = createTemperatureBarChart();
        
        Label barChartTitle = new Label("City Temperatures");
        barChartTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        
        VBox barChartContainer = new VBox(barChartTitle, temperatureBarChart);
        barChartContainer.setPadding(new Insets(10));
        barChartContainer.setPrefHeight(400);
        
        pieChart = new PieChart();
        pieChart.setTitle("Current Weather Distribution");
        pieChart.setPrefHeight(300);

        VBox charts = new VBox(10, barChartContainer, pieChart);
        charts.setPadding(new Insets(10));
        VBox.setVgrow(barChartContainer, Priority.ALWAYS);
        VBox.setVgrow(pieChart, Priority.ALWAYS);

        /* ---------- right side – visit planner ---------- */
        Label plannerTitle = new Label("City Visit Planner (select a city in left list)");
        CheckBox museumChk  = new CheckBox("Museum visit");
        CheckBox foodChk    = new CheckBox("Visit Shopping Mall");
        CheckBox boatChk    = new CheckBox("Visit City Center");
        CheckBox walkingChk = new CheckBox("Walking in the park");

        Label costLbl     = new Label("Total cost: 0 $");
        Label durationLbl = new Label("Duration: 0 h");

        Button computeBtn = new Button("Compute itinerary");
        computeBtn.setOnAction(e -> {
            City selected = filteredListView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                return;
            }

            CityVisit visit = new BasicVisit(selected);
            if (museumChk.isSelected())  visit = new MuseumVisit(visit);
            if (foodChk.isSelected())    visit = new ShoppingMallVisit(visit);
            if (boatChk.isSelected())    visit = new VisitCityCenter(visit);
            if (walkingChk.isSelected()) visit = new WalkingTour(visit);

            costLbl.setText(String.format("Total cost: %.2f $", visit.cost()));
            durationLbl.setText(String.format("Duration: %.1f h", visit.durationHours()));
        });

        VBox planner = new VBox(8, plannerTitle, museumChk, foodChk, boatChk, walkingChk, computeBtn, costLbl, durationLbl);
        planner.setPadding(new Insets(10));
        planner.setPrefWidth(220);

        /* ---------- overall layout ---------- */
        BorderPane root = new BorderPane();
        root.setLeft(left);
        root.setCenter(charts);
        root.setRight(planner);

        Scene scene = new Scene(root, 1180, 700);
        primaryStage.setScene(scene);
        primaryStage.setTitle("SENG-324 – City Explorer");
        primaryStage.show();

        /* ---------- observer: update pie chart every 3 s ---------- */
        WeatherProvider provider = new WeatherProvider();
        Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(provider, 0, 3000);

        // whenever any city weather or temperature changes, update UI
        CityRepository.getInstance().getCities().forEach(c -> {
            c.addPropertyChangeListener(evt -> {
                Platform.runLater(() -> {
                    if ("weather".equals(evt.getPropertyName())) {
                        refreshPieChart();
                    }
                    // Refresh temperature visualizations for any property change
                    if ("temperature".equals(evt.getPropertyName()) || "weather".equals(evt.getPropertyName())) {
                        refreshTemperatureBarChart();
                    }
                });
            });
        });

        refreshPieChart();
        refreshTemperatureBarChart();
    }
    
    /** Creates a bar chart showing city temperatures. */
    private BarChart<String, Number> createTemperatureBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis(0, 35, 5);
        xAxis.setLabel("City");
        yAxis.setLabel("Temperature (°C)");
        
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setTitle("City Temperatures");
        chart.setLegendVisible(true);
        chart.setAnimated(false);
        chart.setCategoryGap(0);
        chart.setBarGap(1);
        
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Temperature");
        
        for (City city : CityRepository.getInstance().getCities()) {
            XYChart.Data<String, Number> data = new XYChart.Data<>(city.getName(), city.getTemperature());
            series.getData().add(data);
        }
        
        chart.getData().add(series);
        
        // Set bar color to red
        series.getData().forEach(data -> 
            data.getNode().setStyle("-fx-bar-fill: #ff5555;")
        );
        
        return chart;
    }
    
    /** Refreshes the temperature bar chart with current values */
    private void refreshTemperatureBarChart() {
        if (temperatureBarChart != null && !temperatureBarChart.getData().isEmpty()) {
            XYChart.Series<String, Number> series = temperatureBarChart.getData().get(0);
            series.getData().clear();
            
            for (City city : CityRepository.getInstance().getCities()) {
                XYChart.Data<String, Number> data = new XYChart.Data<>(city.getName(), city.getTemperature());
                series.getData().add(data);
            }
            
            // Set bar color to red
            Platform.runLater(() -> {
                series.getData().forEach(data -> 
                    data.getNode().setStyle("-fx-bar-fill: #ff5555;")
                );
            });
        }
    }

    /** Filters left‑hand cityData list by weather */
    private void applyFilter(WeatherState state) {
        if (state == null) {
            cityData.setAll(CityRepository.getInstance().getCities());
        } else {
            List<City> filtered = CityRepository.getInstance()
                                                .getCities()
                                                .stream()
                                                .filter(c -> c.getWeather() == state)
                                                .collect(Collectors.toList());
            cityData.setAll(filtered);
        }
        refreshPieChart();
    }

    /** Re‑paints pie chart based on current {@code cityData} list. */
    private void refreshPieChart() {
        Map<WeatherState, Integer> counter = new EnumMap<>(WeatherState.class);
        for (WeatherState ws : WeatherState.values()) counter.put(ws, 0);
        for (City c : cityData) counter.merge(c.getWeather(), 1, Integer::sum);

        ObservableList<PieChart.Data> slices = FXCollections.observableArrayList();
        counter.forEach((ws, cnt) -> slices.add(new PieChart.Data(ws.name(), cnt)));
        pieChart.setData(slices);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
