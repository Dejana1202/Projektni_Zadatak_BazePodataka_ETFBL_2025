package com.example.projekat_bp_spedicija;

import com.example.dbcontroller.DispecerController;
import com.example.model.Dispecer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ControllerDispecer implements Initializable {
    @FXML
    private Parent root;
    @FXML
    private Scene scene;
    @FXML
    private Stage stage;
    @FXML
    private TableColumn<Dispecer, String> column_adresaStanovanja;

    @FXML
    private TableColumn<Dispecer, String> column_ime;

    @FXML
    private TableColumn<Dispecer, String> column_jmb;

    @FXML
    private TableColumn<Dispecer, String> column_pozicija;

    @FXML
    private TableColumn<Dispecer, String> column_prezime;

    @FXML
    private TableView<Dispecer> tableDispecer;
    @FXML
    private TextField textField_pretraga;
    @FXML
    private Button button_pocetna;

    public void pocetna(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("main.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
    public void posiljke(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("posiljka.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        //stage.setResizable(false);
        stage.show();
    }
    public void ugovoriKlijentSpedicija(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("ugovoriKS.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        //stage.setResizable(false);
        stage.show();
    }
    public void ugovoriSpedicijaPrevoznik(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("ugovoriSP.fxml"));
        scene = new Scene(root);
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        //stage.setResizable(false);
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initializePomocna();
        filter();
    }
    public void initializePomocna() {
        List<Dispecer> dispeceri = DispecerController.selectAll();
        ObservableList<Dispecer> obsD = FXCollections.observableArrayList(dispeceri);
        tableDispecer.setItems(obsD);
        column_jmb.setCellValueFactory(new PropertyValueFactory<>("jmb"));
        column_ime.setCellValueFactory(new PropertyValueFactory<>("ime"));
        column_prezime.setCellValueFactory(new PropertyValueFactory<>("prezime"));
        column_adresaStanovanja.setCellValueFactory(new PropertyValueFactory<>("adresaStanovanja"));
        column_pozicija.setCellValueFactory(new PropertyValueFactory<>("pozicija"));
    }
    public void filter()
    {
        List<Dispecer> dispeceri = DispecerController.selectAll();
        ObservableList<Dispecer> obsD = FXCollections.observableArrayList(dispeceri);
        tableDispecer.setItems(obsD);
        column_jmb.setCellValueFactory(new PropertyValueFactory<>("jmb"));
        column_ime.setCellValueFactory(new PropertyValueFactory<>("ime"));
        column_prezime.setCellValueFactory(new PropertyValueFactory<>("prezime"));
        column_adresaStanovanja.setCellValueFactory(new PropertyValueFactory<>("adresaStanovanja"));
        column_pozicija.setCellValueFactory(new PropertyValueFactory<>("pozicija"));

        FilteredList<Dispecer> fld = new FilteredList<>(obsD, b -> true);
        textField_pretraga.textProperty().addListener((observable, oldValue, newValue) -> {
            fld.setPredicate(dispecer -> {
                if(newValue == null || newValue.isEmpty())
                {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();

                if(dispecer.getIme().toLowerCase().indexOf(lowerCaseFilter) != -1)
                    return true;
                else
                    return false;
            });
            SortedList<Dispecer> slp = new SortedList<>(fld);
            slp.comparatorProperty().bind(tableDispecer.comparatorProperty());
            tableDispecer.setItems(slp);
        });
    }

    public static String pronadjiImeZaJMB(List<Dispecer> listaDispecera, String trazeniJmb) {
        for (Dispecer dispecer : listaDispecera) {
            if (dispecer.getJmb().equals(trazeniJmb)) {
                return dispecer.getIme();
            }
        }
        return null;
    }

}
