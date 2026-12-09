/*
* File: TravelController.java
* Author: Szász Benedek
* Copyright: 2026, Szász Benedek
* Group: Szoft II-N
* Date: 2026-12-09
* Github: https://github.com/BenedekSzasz
* Licenc: MIT
*/

package com.example;

import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

public class TravelController {

    @FXML
    private TableColumn<Travel, String> attractionCol;

    @FXML
    private TableColumn<Travel, String> cityCol;

    @FXML
    private TableColumn<Travel, String> countryCol;

    @FXML
    private TableColumn<Travel, Integer> idCol;

    @FXML
    private TableView<Travel> travelTable;

    List<Travel> travelList;

    @FXML
    private void initialize() {
        System.out.println("init.....");
        initCols();
        // startLoad();
        initTable();
    }

    // void startLoad() {
    //     TravelRepository repo = new TravelRepository();
    //     travelList = repo.findAll();
    //     travelTable.getItems().addAll(travelList);
    // }

    private void initCols() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        countryCol.setCellValueFactory(new PropertyValueFactory<>("country"));
        cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
        attractionCol.setCellValueFactory(new PropertyValueFactory<>("attraction"));
    }

    private void initTable() {
        TravelRepository travRep = new TravelRepository();
        travelList = travRep.findAll();
        travelTable.getItems().addAll(travelList);
    }


    @FXML
    void onClickAboutButton(ActionEvent event) {
        showAbout();
    }

    private void showAbout() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("travel");
        alert.setContentText("Készítette: Szász Benedek\n2026-12-09\nVerzió: 0.0.1\nSzoft II-N");
        alert.initOwner(App.currenStage);
        alert.showAndWait();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

}
