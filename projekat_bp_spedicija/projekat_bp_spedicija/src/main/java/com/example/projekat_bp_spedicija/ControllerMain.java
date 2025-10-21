package com.example.projekat_bp_spedicija;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

import java.io.IOException;

public class ControllerMain {
    private Parent root;
    private Scene scene;
    private Stage stage;
    public void klijenti(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("klijent.fxml"));
        stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        scene = new Scene(root);
        stage.setScene(scene);
     //   stage.setResizable(false);
        stage.show();
    }
    public void prevoznici(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("prevoznik.fxml"));
        stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        //   stage.setResizable(false);
        stage.show();
    }
    public void zaposleni(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("zaposleni.fxml"));
        stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        //   stage.setResizable(false);
        stage.show();
    }
    public void dispeceri(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("dispecer.fxml"));
        stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        //   stage.setResizable(false);
        stage.show();
    }
    public void posiljke(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("posiljka.fxml"));
        stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        //   stage.setResizable(false);
        stage.show();
    }
    public void skladiste(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("skladiste.fxml"));
        stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        //   stage.setResizable(false);
        stage.show();
    }
    public void ugovoriKlijentSpedicija(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("ugovoriKS.fxml"));
        stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        //   stage.setResizable(false);
        stage.show();
    }
    public void ugovoriSpedicijaPrevoznik(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("ugovoriSP.fxml"));
        stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        //   stage.setResizable(false);
        stage.show();
    }
    public void sviUgovoriZaPosiljke(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("ugovori.fxml"));
        stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        //   stage.setResizable(false);
        stage.show();
    }
}
